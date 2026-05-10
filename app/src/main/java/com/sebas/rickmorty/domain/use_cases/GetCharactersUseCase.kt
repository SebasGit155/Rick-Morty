package com.sebas.rickmorty.domain.use_cases

import androidx.paging.PagingData
import com.sebas.rickmorty.domain.model.CharacterModel
import com.sebas.rickmorty.domain.repository.CharacterRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetCharactersUseCase @Inject constructor(
    private val repository: CharacterRepository
) {
    // Añadimos parámetros opcionales
    operator fun invoke(name: String? = null, status: String? = null): Flow<PagingData<CharacterModel>> {
        return repository.getCharacters(name, status)
    }
}