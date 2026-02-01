package net.iessochoa.sergiocontreras.rickandmortyapi.ui.screens

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import net.iessochoa.sergiocontreras.rickandmortyapi.data.RickAndMortyRepository


class CharacterScreenViewModel: ViewModel() {
    private val _uiState = MutableStateFlow(CharacterScreenUiState())
    //Se usa en el CharactersScreen
    val uiState: StateFlow<CharacterScreenUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            val response = RickAndMortyRepository.getCharacters() //El getCharacters declarado en RickAndMortyRepository
            val characters = response.results //Results = en la clase de los dtos (RickAndMortyResponse)

            _uiState.update { currentState ->
                currentState.copy(
                    characters = characters
                )
            }
        }
    }
}