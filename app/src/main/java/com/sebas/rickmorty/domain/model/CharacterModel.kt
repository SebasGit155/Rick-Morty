package com.sebas.rickmorty.domain.model

data class CharacterModel(
    val id: Int,
    val name: String,
    val status: CharacterStatus,
    val species: String,
    val gender: String,
    val imageUrl: String,
    val originName: String,
    val locationName: String
)

enum class CharacterStatus { Alive, Dead, Unknown }