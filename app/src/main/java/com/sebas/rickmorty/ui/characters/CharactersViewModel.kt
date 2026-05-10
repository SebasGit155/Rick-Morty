package com.sebas.rickmorty.ui.characters

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.cachedIn
import com.sebas.rickmorty.domain.use_cases.GetCharactersUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.flatMapLatest
import javax.inject.Inject

@HiltViewModel
class CharactersViewModel @Inject constructor(
    private val getCharactersUseCase: GetCharactersUseCase
) : ViewModel() {

    var searchQuery by mutableStateOf("")
        private set

    var selectedStatus: String? by mutableStateOf("All")
        private set

    private val _filterState = MutableStateFlow(Pair("", "All"))

    val charactersFlow = _filterState
        .flatMapLatest { (name, status) ->
            // Si el status es "All", lo mandamos nulo a la API
            val statusFilter = if (status == "All") null else status
            getCharactersUseCase(name = name, status = statusFilter)
        }
        .cachedIn(viewModelScope)

    fun onSearchQueryChanged(newQuery: String) {
        searchQuery = newQuery
        updateFilters()
    }

    fun onStatusChanged(newStatus: String?) {
        selectedStatus = newStatus

        updateFilters()
    }

    private fun updateFilters() {
        // Al actualizar el valor del StateFlow, flatMapLatest "se despierta",
        // cancela la petición anterior y lanza una nueva con estos filtros.
        _filterState.value = Pair(searchQuery, selectedStatus ?: "All")
    }

}