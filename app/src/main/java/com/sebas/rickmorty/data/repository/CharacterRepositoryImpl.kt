package com.sebas.rickmorty.data.repository

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import androidx.paging.map
import com.sebas.rickmorty.data.mapper.toDomain
import com.sebas.rickmorty.data.paging.CharacterPagingSource
import com.sebas.rickmorty.data.remote.RickAndMortyApi
import com.sebas.rickmorty.domain.model.CharacterModel
import com.sebas.rickmorty.domain.repository.CharacterRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class CharacterRepositoryImpl @Inject constructor(
    private val api: RickAndMortyApi
) : CharacterRepository {

    override fun getCharacters(name: String?, status: String?): Flow<PagingData<CharacterModel>> {
        return Pager(
            config = PagingConfig(
                pageSize = 20,
                prefetchDistance = 1, // Empieza a cargar la siguiente página antes de llegar al final
                enablePlaceholders = false //espacios vacios temporales
            ),
            pagingSourceFactory = { CharacterPagingSource(api, name, status) }
        ).flow.map { pagingData ->
            // CharacterDto en CharacterModel (Domain)
            pagingData.map { it.toDomain() }
        }
    }
}