package net.iessochoa.sergiocontreras.rickandmortyapi.ui.screens

import net.iessochoa.sergiocontreras.rickandmortyapi.network.RickAndMortyCharacterDto

data class CharacterScreenUiState (
    //Se crea la lista de los personajes
    val characters: List<RickAndMortyCharacterDto> = emptyList()
)