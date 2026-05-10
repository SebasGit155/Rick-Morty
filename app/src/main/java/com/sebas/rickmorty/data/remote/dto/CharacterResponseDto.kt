package com.sebas.rickmorty.data.remote.dto

data class CharacterResponseDto(
    val info: InfoDto,
    val results: List<CharacterDto>
)

data class CharacterDto(
    val id: Int,
    val name: String,
    val status: String,
    val species: String,
    val gender: String,
    val origin: LocationDto,
    val image: String,
    val location: LocationDto
)

data class LocationDto(val name: String, val url: String)
data class InfoDto(val count: Int, val pages: Int, val next: String?, val prev: String?)