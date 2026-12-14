package com.grig.myanimelist.ui.search

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.grig.core.theme.AppTheme

/** Plain status text for the search screen: whole-screen errors, "no results", or a failed section. */
@Composable
fun SearchMessage(
    text: String,
    modifier: Modifier = Modifier,
    isError: Boolean = false
) {
    Text(
        text = text,
        style = MaterialTheme.typography.bodyMedium,
        color = if (isError) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.onSurfaceVariant,
        textAlign = TextAlign.Center,
        modifier = modifier.padding(16.dp)
    )
}

@Preview(name = "Search Message", showBackground = true)
@Composable
private fun SearchMessagePreview() {
    AppTheme(darkTheme = false) {
        SearchMessage(text = "No results found")
    }
}

@Preview(name = "Search Message - Error Dark", showBackground = true, backgroundColor = 0xFF1A1724)
@Composable
private fun SearchMessageErrorDarkPreview() {
    AppTheme(darkTheme = true) {
        SearchMessage(text = "Couldn't load manga results", isError = true)
    }
}
