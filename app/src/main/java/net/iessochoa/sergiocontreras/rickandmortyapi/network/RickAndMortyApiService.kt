package net.iessochoa.sergiocontreras.rickandmortyapi.network

import retrofit2.http.GET

interface RickAndMortyApiService {

    @GET("character") //LLama en la api a la url https://rickandmortyapi.com/api/character
    suspend fun getCharacters(): RickAndMortyResponse //El response esta en la clase de los dtos

}