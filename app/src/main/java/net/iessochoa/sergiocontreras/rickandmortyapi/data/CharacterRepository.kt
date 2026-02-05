package net.iessochoa.sergiocontreras.rickandmortyapi.data

import kotlinx.serialization.json.Json
import net.iessochoa.sergiocontreras.rickandmortyapi.network.RickAndMortyApiService
import okhttp3.MediaType.Companion.toMediaType
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory

object RickAndMortyRepository {
    //La url de la api
    private val baseUrl = "https://rickandmortyapi.com/api/"

    //Crear el retrofit (Singleton, para el ex)
    private val retrofit: Retrofit by lazy {
        Retrofit.Builder()
            .addConverterFactory(Json {
                ignoreUnknownKeys = true //Pq hay campos q yo no uso
                coerceInputValues = true //Intento de serialization si hay valores raros
            }.asConverterFactory("application/json".toMediaType())) //Transformar a dto
            .baseUrl(baseUrl)
            .build()
    }


    //Crear el servicio
    private val retrofitService: RickAndMortyApiService by lazy {
        retrofit.create(RickAndMortyApiService::class.java)
    }

    //Se usa en el viewModel (getCharacters está en el service)
    suspend fun getCharacters() = retrofitService.getCharacters()


}