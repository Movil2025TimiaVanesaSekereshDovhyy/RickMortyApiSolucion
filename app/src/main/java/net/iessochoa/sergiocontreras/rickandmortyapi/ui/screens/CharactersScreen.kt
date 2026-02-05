package net.iessochoa.sergiocontreras.rickandmortyapi.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import net.iessochoa.sergiocontreras.rickandmortyapi.ui.screens.RequestStatus
import androidx.lifecycle.viewmodel.compose.viewModel
import net.iessochoa.sergiocontreras.rickandmortyapi.ui.components.CharacterCard

@Composable
fun CharactersScreen(
    modifier: Modifier = Modifier,
    uiState: CharacterScreenUiState,
    onRetryClick: () -> Unit
    //viewModel: CharacterScreenViewModel = viewModel()
) {
    //val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text("Rick & Morty Retrofit", style = MaterialTheme.typography.headlineMedium)

        Spacer(modifier = Modifier.height(16.dp))

        // Resultados
        when (val status = uiState.requestStatus) {

            //Si esta cargando, sale el circulo
            is RequestStatus.IsLoading -> {
                CircularProgressIndicator()
            }

            //Si da error
            is RequestStatus.Error -> {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("Error: ${status.message}")
                    Spacer(modifier = Modifier.height(16.dp))
                    Button(onClick = onRetryClick) { //Para volver a intentar
                        Text("Reintentar")
                    }
                }
            }

            //Si va bien
            is RequestStatus.Success -> {
                LazyVerticalGrid(
                    modifier = Modifier.weight(1f),
                    columns = GridCells.Fixed(2),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(status.characters) { character ->
                        CharacterCard(character)
                    }
                }
            }


            //Idle = está sin datos
            is RequestStatus.Idle -> {
                Text("Cargando personajes…")
            }
        }
    }
}
