package net.iessochoa.sergiocontreras.rickandmortyapi.network

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class RickAndMortyResponse( //TODO SALE DEL MISMO JSON (Mismo url)
    @SerialName(value="info") val pageInfo: PageInfo,
    @SerialName(value="results") val results: List<RickAndMortyCharacterDto>
)


@Serializable //Sale de https://rickandmortyapi.com/api/character
data class PageInfo(
    @SerialName(value="count") val count: Int,
    @SerialName(value="pages") val pages: Int,
    @SerialName(value="next") val next: String?,
    @SerialName(value="prev") val  prev: String?
)


@Serializable //Sale de https://rickandmortyapi.com/api/character
data class RickAndMortyCharacterDto(
    @SerialName(value="id") val id: Int, //Value= Como se llama en la api
    @SerialName(value="name") val name: String,
    @SerialName(value="status") val status: String,
    @SerialName(value="species") val species: String,
    //Para la foto
    @SerialName("image") val imageUrl: String
)

/**
 * JSON	        Kotlin
 * "texto"	    String
 * 123	        Int
 * true / false	Boolean
 * { ... }	    data class
 * [ ... ]	    List
 * null	        T?
 */