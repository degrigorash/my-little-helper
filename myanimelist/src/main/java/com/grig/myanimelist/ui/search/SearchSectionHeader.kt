package com.grig.myanimelist.ui.search

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.grig.core.theme.AppTheme
import com.grig.core.theme.AppThemeExtended

@Composable
fun SearchSectionHeader(
    title: String,
    modifier: Modifier = Modifier
) {
    Text(
        text = title,
        style = MaterialTheme.typography.titleMedium,
        fontWeight = FontWeight.Bold,
        color = AppThemeExtended.colorScheme.headerText,
        modifier = modifier
            .fillMaxWidth()
            .padding(top = 8.dp, bottom = 4.dp)
    )
}

@Preview(name = "Search Section Header", showBackground = true)
@Composable
private fun SearchSectionHeaderPreview() {
    AppTheme(darkTheme = false) {
        SearchSectionHeader(title = "Anime")
    }
}

@Preview(name = "Search Section Header - Dark", showBackground = true, backgroundColor = 0xFF1A1724)
@Composable
private fun SearchSectionHeaderDarkPreview() {
    AppTheme(darkTheme = true) {
        SearchSectionHeader(title = "Manga")
    }
}
