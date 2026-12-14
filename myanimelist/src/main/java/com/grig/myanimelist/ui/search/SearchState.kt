package com.grig.myanimelist.ui.search

import com.grig.myanimelist.data.model.anime.MalAnime
import com.grig.myanimelist.data.model.manga.MalManga

sealed interface SearchState {
    val query: String

    data class Idle(
        override val query: String = ""
    ) : SearchState

    data class Searching(
        override val query: String
    ) : SearchState

    /** At least one section has items or failed; the other may be empty or failed. */
    data class Results(
        override val query: String,
        val anime: SearchSection<MalAnime>,
        val manga: SearchSection<MalManga>
    ) : SearchState

    data class NoResults(
        override val query: String
    ) : SearchState

    /** Both anime and manga requests failed. */
    data class Error(
        override val query: String,
        val message: String
    ) : SearchState
}

/** Outcome of one media type's search, shown as one section of the combined list. */
sealed interface SearchSection<out T> {

    data class Items<T>(val items: List<T>) : SearchSection<T>

    data class Failed(val message: String) : SearchSection<Nothing>

    data object Empty : SearchSection<Nothing>
}
