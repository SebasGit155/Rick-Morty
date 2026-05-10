package com.sebas.rickmorty.data.paging

import android.os.Build
import androidx.annotation.RequiresExtension
import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.sebas.rickmorty.data.remote.RickAndMortyApi
import com.sebas.rickmorty.data.remote.dto.CharacterDto
import kotlinx.coroutines.delay

class CharacterPagingSource(
    private val api: RickAndMortyApi,
    private val name: String?,
    private val status: String?
) : PagingSource<Int, CharacterDto>() {

    //Desde que pag recargar cuando se refresca la lista
    override fun getRefreshKey(state: PagingState<Int, CharacterDto>): Int? {
        return state.anchorPosition?.let { anchorPosition ->
            state.closestPageToPosition(anchorPosition)?.prevKey?.plus(1) //busca la pag mas cercana a la pos
                ?: state.closestPageToPosition(anchorPosition)?.nextKey?.minus(1)
        }
    }

    @RequiresExtension(extension = Build.VERSION_CODES.S, version = 7)
    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, CharacterDto> {
        val page = params.key ?: 1 //OBTENER PAG ACTUAL
        return try {
            val response = api.getCharacters(
                page = page,
                name = name,
                status = status)
            val characters = response.results

            LoadResult.Page(
                data = characters,
                prevKey = if (page == 1) null else page - 1,
                nextKey = if (characters.isEmpty() || response.info.next == null) null else page + 1
            )
        } catch (exception: Exception) {
            if (exception is retrofit2.HttpException) {
                if (exception.code() == 429) {
                    delay(3000) // Esperamos a que el servidor se desbloquee
                }
            }
            LoadResult.Error(exception)
        }
    }
}