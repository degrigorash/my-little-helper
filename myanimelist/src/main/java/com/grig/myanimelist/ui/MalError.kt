package com.grig.myanimelist.ui

import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.grig.core.theme.AppTheme
import com.grig.myanimelist.R
import com.grig.myanimelist.ui.common.MalErrorContent
import com.grig.myanimelist.ui.home.MalTab
import okhttp3.ResponseBody.Companion.toResponseBody
import retrofit2.HttpException
import retrofit2.Response
import java.io.IOException

@Composable
fun MalError(
    activeTab: MalTab,
    exception: Throwable?,
    onRetry: () -> Unit
) {
    val isNetworkError = exception?.cause is IOException ||
        exception is IOException
    // MAL answers 404 on /users/{name}/… when no account has that exact username.
    val isUserNotFound = (exception as? HttpException)?.code() == HTTP_NOT_FOUND

    val listName = when (activeTab) {
        MalTab.Anime -> stringResource(R.string.list_name_anime)
        MalTab.Manga -> stringResource(R.string.list_name_manga)
    }

    val title = when {
        isNetworkError -> stringResource(R.string.error_no_internet)
        isUserNotFound -> stringResource(R.string.error_user_not_found)
        else -> stringResource(R.string.error_something_went_wrong)
    }
    val description = when {
        isNetworkError -> stringResource(R.string.error_no_internet_description)
        isUserNotFound -> stringResource(R.string.error_user_not_found_description)
        else -> stringResource(R.string.error_load_list_description, listName)
    }

    MalErrorContent(
        title = title,
        description = description,
        onRetry = onRetry
    )
}

private const val HTTP_NOT_FOUND = 404

@Preview(name = "MalError - General")
@Composable
private fun MalErrorPreview() {
    AppTheme(darkTheme = false) {
        MalError(
            activeTab = MalTab.Anime,
            exception = RuntimeException("Something went wrong"),
            onRetry = {}
        )
    }
}

@Preview(name = "MalError - Network Dark")
@Composable
private fun MalErrorNetworkDarkPreview() {
    AppTheme(darkTheme = true) {
        MalError(
            activeTab = MalTab.Manga,
            exception = IOException("No internet"),
            onRetry = {}
        )
    }
}

private val userNotFoundException = HttpException(
    Response.error<Unit>(HTTP_NOT_FOUND, "{\"error\":\"not_found\"}".toResponseBody())
)

@Preview(name = "MalError - User Not Found")
@Composable
private fun MalErrorUserNotFoundPreview() {
    AppTheme(darkTheme = false) {
        MalError(
            activeTab = MalTab.Anime,
            exception = userNotFoundException,
            onRetry = {}
        )
    }
}

@Preview(name = "MalError - User Not Found Dark")
@Composable
private fun MalErrorUserNotFoundDarkPreview() {
    AppTheme(darkTheme = true) {
        MalError(
            activeTab = MalTab.Anime,
            exception = userNotFoundException,
            onRetry = {}
        )
    }
}
