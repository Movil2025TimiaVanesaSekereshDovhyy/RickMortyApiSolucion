package net.iessochoa.sergiocontreras.rickandmortyapi

import android.view.View
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import net.iessochoa.sergiocontreras.rickandmortyapi.ui.screens.CharacterScreenViewModel
import net.iessochoa.sergiocontreras.rickandmortyapi.ui.screens.CharactersScreen

@Composable
fun RickAndMortyApp() {
    val viewModel: CharacterScreenViewModel = viewModel()
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
        //TODO
        CharactersScreen(
            modifier = Modifier.padding(innerPadding),
            uiState = uiState,
            onRetryClick = {viewModel.retry()}
        )
    }
}
