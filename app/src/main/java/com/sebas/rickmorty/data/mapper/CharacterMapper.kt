package com.sebas.rickmorty.data.mapper

import com.sebas.rickmorty.data.remote.dto.CharacterDto
import com.sebas.rickmorty.domain.model.CharacterModel
import com.sebas.rickmorty.domain.model.CharacterStatus

fun CharacterDto.toDomain(): CharacterModel {
    return CharacterModel(
        id = id,
        name = name,
        status = when(status.lowercase()) {
            "alive" -> CharacterStatus.Alive
            "dead" -> CharacterStatus.Dead
            else -> CharacterStatus.Unknown
        },
        species = species,
        gender = gender,
        imageUrl = image,
        originName = origin.name,
        locationName = location.name
    )
}