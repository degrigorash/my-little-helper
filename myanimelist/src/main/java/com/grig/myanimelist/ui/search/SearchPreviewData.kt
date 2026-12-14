package com.grig.myanimelist.ui.search

import com.grig.myanimelist.ui.animelist.previewAnimeList
import com.grig.myanimelist.ui.mangalist.previewMangaList

val previewSearchResults = SearchState.Results(
    query = "frieren",
    anime = SearchSection.Items(previewAnimeList),
    manga = SearchSection.Items(previewMangaList)
)

val previewSearchResultsMangaFailed = previewSearchResults.copy(
    manga = SearchSection.Failed("Unable to resolve host \"api.myanimelist.net\"")
)

val previewSearchResultsAnimeEmpty = previewSearchResults.copy(
    anime = SearchSection.Empty
)
