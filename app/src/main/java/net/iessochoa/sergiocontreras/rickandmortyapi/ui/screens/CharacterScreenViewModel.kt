package net.iessochoa.sergiocontreras.rickandmortyapi.ui.screens

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import net.iessochoa.sergiocontreras.rickandmortyapi.data.RickAndMortyRepository


class CharacterScreenViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(CharacterScreenUiState())

    //Se usa en el CharactersScreen
    val uiState: StateFlow<CharacterScreenUiState> = _uiState.asStateFlow()

    init {
        loadCharacters()
    }

    private fun loadCharacters() {
        viewModelScope.launch {

            // Ponerlo a cargar
            _uiState.update { it.copy(requestStatus = RequestStatus.IsLoading) }

            try {
                val response =
                    RickAndMortyRepository.getCharacters() //El getCharacters declarado en RickAndMortyRepository
                val characters =
                    response.results //Results = en la clase de los dtos (RickAndMortyResponse)

                _uiState.update { currentState ->
                    currentState.copy(
                        characters = characters,
                        requestStatus = RequestStatus.Success(characters) //Para q no este en loading todo el rato, hay q actualizar
                    )
                }
            } catch (e: Exception) {
                e.printStackTrace()
                _uiState.update {
                    //Actualizar si da error
                    it.copy(
                        requestStatus = RequestStatus.Error(
                            e.message ?: "Error desconocido"
                        )
                    )
                }
            }
        }

    }

    fun retry() {
        loadCharacters()
    }

}