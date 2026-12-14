package com.grig.myanimelist.ui.search

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.unit.dp
import com.grig.core.theme.AppThemeExtended
import com.grig.myanimelist.ui.MalSearchBar

@Composable
fun SearchScreen(
    viewModel: SearchViewModel,
    navigateBack: () -> Unit,
    navigateToAnimeDetail: (Int) -> Unit,
    navigateToMangaDetail: (Int) -> Unit
) {
    val state by viewModel.state.collectAsState()
    val keyboardController = LocalSoftwareKeyboardController.current
    val colors = AppThemeExtended.colorScheme

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(brush = Brush.verticalGradient(listOf(colors.gradientBackgroundTop, colors.gradientBackgroundBottom)))
    ) {
        MalSearchBar(
            query = state.query,
            onQueryChange = viewModel::onQueryChange,
            onBack = navigateBack,
            placeholder = "Search anime and manga..."
        )

        AnimatedVisibility(visible = state is SearchState.Searching) {
            LinearProgressIndicator(modifier = Modifier.fillMaxWidth())
        }

        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .navigationBarsPadding()
        ) {
            when (val currentState = state) {
                is SearchState.Searching -> CircularProgressIndicator(
                    modifier = Modifier
                        .size(48.dp)
                        .align(Alignment.Center)
                )
                is SearchState.Results -> SearchResultsList(
                    anime = currentState.anime,
                    manga = currentState.manga,
                    onAnimeClick = {
                        keyboardController?.hide()
                        navigateToAnimeDetail(it.id)
                    },
                    onMangaClick = {
                        keyboardController?.hide()
                        navigateToMangaDetail(it.id)
                    }
                )
                is SearchState.Error -> SearchMessage(
                    text = currentState.message,
                    isError = true,
                    modifier = Modifier.align(Alignment.Center)
                )
                is SearchState.NoResults -> SearchMessage(
                    text = "No results found",
                    modifier = Modifier.align(Alignment.Center)
                )
                is SearchState.Idle -> Unit
            }
        }
    }
}
