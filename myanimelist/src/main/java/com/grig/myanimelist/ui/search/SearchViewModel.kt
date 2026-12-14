package com.grig.myanimelist.ui.search

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.grig.myanimelist.MalRoute
import com.grig.myanimelist.data.MalRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.async
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SearchViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val malRepository: MalRepository
) : ViewModel() {

    private val _state = MutableStateFlow<SearchState>(SearchState.Idle())
    val state: StateFlow<SearchState> = _state.asStateFlow()

    private var searchJob: Job? = null

    init {
        val initialQuery = savedStateHandle.toRoute<MalRoute.Search>().query
        if (initialQuery.isNotBlank()) {
            onQueryChange(initialQuery)
        }
    }

    fun onQueryChange(query: String) {
        searchJob?.cancel()
        if (query.length < 3) {
            _state.value = SearchState.Idle(query = query)
            return
        }
        _state.value = SearchState.Searching(query = query)
        searchJob = viewModelScope.launch {
            delay(400)
            val animeRequest = async { malRepository.searchAnime(query) }
            val mangaRequest = async { malRepository.searchManga(query) }

            val anime = animeRequest.await().toSection { list -> list.data.map { it.anime } }
            val manga = mangaRequest.await().toSection { list -> list.data.map { it.manga } }

            _state.value = when {
                anime is SearchSection.Failed && manga is SearchSection.Failed ->
                    SearchState.Error(query = query, message = anime.message)
                anime is SearchSection.Empty && manga is SearchSection.Empty ->
                    SearchState.NoResults(query = query)
                else -> SearchState.Results(query = query, anime = anime, manga = manga)
            }
        }
    }

    private fun <R, T> Result<R>.toSection(items: (R) -> List<T>): SearchSection<T> =
        fold(
            onSuccess = { response ->
                val list = items(response)
                if (list.isEmpty()) SearchSection.Empty else SearchSection.Items(list)
            },
            onFailure = { error -> SearchSection.Failed(error.message ?: "Search failed") }
        )
}
