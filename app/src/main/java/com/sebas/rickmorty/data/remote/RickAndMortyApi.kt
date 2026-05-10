package com.sebas.rickmorty.data.remote

import com.sebas.rickmorty.data.remote.dto.CharacterResponseDto
import retrofit2.http.GET
import retrofit2.http.Query

interface RickAndMortyApi {

    @GET("character")
    suspend fun getCharacters(
        @Query("page") page: Int,
        @Query("name") name: String?,
        @Query("status") status: String?
    ): CharacterResponseDto

    companion object {
        const val BASE_URL = "https://rickandmortyapi.com/api/"
    }
}