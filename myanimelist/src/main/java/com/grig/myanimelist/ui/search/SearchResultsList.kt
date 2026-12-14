package com.grig.myanimelist.ui.search

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.grig.core.theme.AppTheme
import com.grig.core.theme.AppThemeExtended
import com.grig.myanimelist.data.model.anime.MalAnime
import com.grig.myanimelist.data.model.manga.MalManga
import com.grig.myanimelist.ui.animesearch.AnimeSearchResultItem
import com.grig.myanimelist.ui.mangasearch.MangaSearchResultItem

/** One list with an "Anime" section followed by a "Manga" section. Empty sections are hidden. */
@Composable
fun SearchResultsList(
    anime: SearchSection<MalAnime>,
    manga: SearchSection<MalManga>,
    onAnimeClick: (MalAnime) -> Unit,
    onMangaClick: (MalManga) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier,
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        section(
            key = "anime",
            title = "Anime",
            section = anime,
            itemKey = { "anime-${it.id}" }
        ) { AnimeSearchResultItem(anime = it, onClick = { onAnimeClick(it) }) }

        section(
            key = "manga",
            title = "Manga",
            section = manga,
            itemKey = { "manga-${it.id}" }
        ) { MangaSearchResultItem(manga = it, onClick = { onMangaClick(it) }) }
    }
}

private fun <T> LazyListScope.section(
    key: String,
    title: String,
    section: SearchSection<T>,
    itemKey: (T) -> Any,
    itemContent: @Composable (T) -> Unit
) {
    if (section is SearchSection.Empty) return
    item(key = "$key-header") { SearchSectionHeader(title = title) }
    when (section) {
        is SearchSection.Items -> items(section.items, key = itemKey) { itemContent(it) }
        is SearchSection.Failed -> item(key = "$key-error") {
            SearchMessage(
                text = "Couldn't load ${title.lowercase()} results",
                isError = true,
                modifier = Modifier.fillMaxWidth()
            )
        }
        SearchSection.Empty -> Unit
    }
}

@Composable
private fun PreviewBackground(content: @Composable () -> Unit) {
    val colors = AppThemeExtended.colorScheme
    Box(
        modifier = Modifier.background(
            Brush.verticalGradient(listOf(colors.gradientBackgroundTop, colors.gradientBackgroundBottom))
        )
    ) { content() }
}

@Preview(name = "Search Results List", widthDp = 360, heightDp = 640)
@Composable
private fun SearchResultsListPreview() {
    AppTheme(darkTheme = false) {
        PreviewBackground {
            SearchResultsList(
                anime = previewSearchResults.anime,
                manga = previewSearchResults.manga,
                onAnimeClick = {},
                onMangaClick = {}
            )
        }
    }
}

@Preview(name = "Search Results List - Dark", widthDp = 360, heightDp = 640)
@Composable
private fun SearchResultsListDarkPreview() {
    AppTheme(darkTheme = true) {
        PreviewBackground {
            SearchResultsList(
                anime = previewSearchResults.anime,
                manga = previewSearchResults.manga,
                onAnimeClick = {},
                onMangaClick = {}
            )
        }
    }
}

@Preview(name = "Search Results List - Manga Failed", widthDp = 360, heightDp = 480)
@Composable
private fun SearchResultsListMangaFailedPreview() {
    AppTheme(darkTheme = false) {
        PreviewBackground {
            SearchResultsList(
                anime = previewSearchResultsMangaFailed.anime,
                manga = previewSearchResultsMangaFailed.manga,
                onAnimeClick = {},
                onMangaClick = {}
            )
        }
    }
}

@Preview(name = "Search Results List - Anime Empty", widthDp = 360, heightDp = 480)
@Composable
private fun SearchResultsListAnimeEmptyPreview() {
    AppTheme(darkTheme = false) {
        PreviewBackground {
            SearchResultsList(
                anime = previewSearchResultsAnimeEmpty.anime,
                manga = previewSearchResultsAnimeEmpty.manga,
                onAnimeClick = {},
                onMangaClick = {}
            )
        }
    }
}
