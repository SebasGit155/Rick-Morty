package com.sebas.rickmorty.domain.repository

import androidx.paging.PagingData
import com.sebas.rickmorty.domain.model.CharacterModel
import kotlinx.coroutines.flow.Flow

interface CharacterRepository {
    fun getCharacters(
        name: String? = null,
        status: String? = null): Flow<PagingData<CharacterModel>>
}