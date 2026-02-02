package net.iessochoa.sergiocontreras.rickandmortyapi.ui.screens

import net.iessochoa.sergiocontreras.rickandmortyapi.network.RickAndMortyCharacterDto

data class CharacterScreenUiState (
    //Se crea la lista de los personajes
    val characters: List<RickAndMortyCharacterDto> = emptyList(),
    val requestStatus: RequestStatus = RequestStatus.Idle

)

sealed interface RequestStatus {
    data object Idle : RequestStatus
    data object IsLoading : RequestStatus
    data class Success(val characters: List<RickAndMortyCharacterDto>) : RequestStatus
    data class Error(val message: String = "Error desconocido") : RequestStatus
}
