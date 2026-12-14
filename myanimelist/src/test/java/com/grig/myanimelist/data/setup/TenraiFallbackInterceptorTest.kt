package com.grig.myanimelist.data.setup

import okhttp3.OkHttpClient
import okhttp3.Protocol
import okhttp3.Request
import okhttp3.Response
import org.junit.Assert.assertEquals
import org.junit.Test
import java.io.IOException

class TenraiFallbackInterceptorTest {

    private val tenraiRequest = Request.Builder()
        .url("https://api.tenrai.org/v1/anime/9756/relations")
        .build()

    @Test
    fun `successful Tenrai response is returned as-is`() {
        val client = RecordingClient(tenraiRequest) { request -> response(request, 200) }

        val result = client.execute()

        assertEquals(200, result.code)
        assertEquals("api.tenrai.org", result.request.url.host)
        assertEquals(listOf("api.tenrai.org"), client.requestedHosts)
    }

    @Test
    fun `client errors other than 403 and 429 do not fall back`() {
        val client = RecordingClient(tenraiRequest) { request -> response(request, 404) }

        val result = client.execute()

        assertEquals(404, result.code)
        assertEquals(listOf("api.tenrai.org"), client.requestedHosts)
    }

    @Test
    fun `5xx from Tenrai replays the request against Jikan with v4 prefix`() {
        val client = RecordingClient(tenraiRequest) { request ->
            if (request.url.host == "api.tenrai.org") response(request, 503)
            else response(request, 200)
        }

        val result = client.execute()

        assertEquals(200, result.code)
        assertEquals("api.jikan.moe", result.request.url.host)
        assertEquals("/v4/anime/9756/relations", result.request.url.encodedPath)
        assertEquals(listOf("api.tenrai.org", "api.jikan.moe"), client.requestedHosts)
    }

    @Test
    fun `rate limit and anti-abuse codes fall back`() {
        for (code in listOf(403, 429)) {
            val client = RecordingClient(tenraiRequest) { request ->
                if (request.url.host == "api.tenrai.org") response(request, code)
                else response(request, 200)
            }

            val result = client.execute()

            assertEquals("api.jikan.moe", result.request.url.host)
            assertEquals(200, result.code)
        }
    }

    @Test
    fun `IOException from Tenrai falls back to Jikan`() {
        val client = RecordingClient(tenraiRequest) { request ->
            if (request.url.host == "api.tenrai.org") throw IOException("connect timeout")
            else response(request, 200)
        }

        val result = client.execute()

        assertEquals(200, result.code)
        assertEquals("api.jikan.moe", result.request.url.host)
    }

    @Test
    fun `query parameters survive the fallback rewrite`() {
        val request = Request.Builder()
            .url("https://api.tenrai.org/v1/anime?producers=44&order_by=score&sort=desc&page=1&limit=25")
            .build()
        val client = RecordingClient(request) { req ->
            if (req.url.host == "api.tenrai.org") response(req, 504)
            else response(req, 200)
        }

        val result = client.execute()

        assertEquals("api.jikan.moe", result.request.url.host)
        assertEquals("/v4/anime", result.request.url.encodedPath)
        assertEquals("producers=44&order_by=score&sort=desc&page=1&limit=25", result.request.url.encodedQuery)
    }

    private fun response(request: Request, code: Int): Response = Response.Builder()
        .request(request)
        .protocol(Protocol.HTTP_1_1)
        .code(code)
        .message("test")
        .build()

    /**
     * Runs [request] through a real [OkHttpClient] with [TenraiFallbackInterceptor] installed,
     * answered by [handler] in a terminal interceptor instead of the network. Records each
     * proceeded request's host.
     */
    private class RecordingClient(
        private val request: Request,
        private val handler: (Request) -> Response
    ) {

        val requestedHosts = mutableListOf<String>()

        private val client = OkHttpClient.Builder()
            .addInterceptor(TenraiFallbackInterceptor())
            .addInterceptor { chain ->
                val proceeded = chain.request()
                requestedHosts += proceeded.url.host
                handler(proceeded)
            }
            .build()

        fun execute(): Response = client.newCall(request).execute()
    }
}
