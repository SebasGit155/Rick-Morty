package com.sebas.rickmorty.ui.characters

import android.util.Log
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.rememberLazyGridState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.paging.LoadState
import androidx.paging.compose.collectAsLazyPagingItems
import androidx.paging.compose.itemKey
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.sebas.rickmorty.domain.model.CharacterModel
import com.sebas.rickmorty.ui.components.ErrorMessage
import com.sebas.rickmorty.ui.components.SearchBarField
import com.sebas.rickmorty.ui.components.StatusFiltersSection
import com.sebas.rickmorty.ui.components.StatusIndicator
import com.sebas.rickmorty.ui.theme.SpaceGrotesk
import retrofit2.HttpException
import java.io.IOException


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CharactersView(
    viewModel: CharactersViewModel = hiltViewModel(),
) {
    val characters = viewModel.charactersFlow.collectAsLazyPagingItems()
    var searchQuery = viewModel.searchQuery
    var selectedStatus = viewModel.selectedStatus
    var selectedCharacter by remember { mutableStateOf<CharacterModel?>(null) }
    val modalState = rememberModalBottomSheetState()
    var showmodal by remember { mutableStateOf(false) }
    val sheetState = rememberModalBottomSheetState(
        skipPartiallyExpanded = true // Para que la modal se abra más
    )
    val refreshState = characters.loadState.refresh
    val appendState = characters.loadState.append
    val gridState = rememberLazyGridState()

    val itemCount = characters.itemCount
    Log.d("PagingDebug", "Estado: $refreshState | Items: $itemCount")

    //Cuando el filtro Status cambia, volver a la primera página
    LaunchedEffect(viewModel.selectedStatus) {
        gridState.scrollToItem(0)
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        "Rick & Morty",
                        style = MaterialTheme.typography.titleLarge,
                        fontFamily = SpaceGrotesk,
                        color = MaterialTheme.colorScheme.secondary
                    )
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface
                )
            )
        },
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
        ) {
            // BARRA DE SEPARACIÓN
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(1.dp)
                    .background(MaterialTheme.colorScheme.primary)
            )
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(22.dp)
                    .background(
                        Brush.verticalGradient(
                            0f to MaterialTheme.colorScheme.primary.copy(alpha = 0.30f),
                            0.15f to MaterialTheme.colorScheme.primary.copy(alpha = 0.18f),
                            0.4f to MaterialTheme.colorScheme.primary.copy(alpha = 0.08f),
                            1f to Color.Transparent
                        )
                    )
            )

            // BARRA DE BÚSQUEDA
            SearchBarField(
                query = searchQuery,
                onQueryChange = { viewModel.onSearchQueryChanged(it) },
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp)
            )

            // SECCIÓN DE FILTROS
            StatusFiltersSection(
                selectedStatus = selectedStatus,
                onStatusSelected = { viewModel.onStatusChanged(it) },
                modifier = Modifier
                    .padding(horizontal = 16.dp)
                    .padding(bottom = 8.dp)
            )
            Spacer(modifier = Modifier.height(18.dp))
            HorizontalDivider(color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.2f))
            Spacer(modifier = Modifier.height(18.dp))

            when {
                // LOADING INICIAL
                refreshState is LoadState.Loading && characters.itemCount == 0 -> {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator()
                    }
                }

                // ERROR INICIAL
                refreshState is LoadState.Error -> {

                    val error = refreshState.error

                    val message = when {
                        error is HttpException && error.code() == 404 ->
                            "No characters were found with those filters"

                        error is IOException ->
                            "No internet connection"

                        else ->
                            "An unexpected error occurred"
                    }

                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        ErrorMessage(
                            message = message,
                            onRetry = { characters.retry() }
                        )
                    }
                }

                // LISTA VACÍA
                refreshState is LoadState.NotLoading &&
                        characters.itemCount == 0 -> {

                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "No results found for your search",
                            color = Color.Gray
                        )
                    }
                }

                // CONTENIDO
                else -> {
                    LazyVerticalGrid(
                        state = gridState,
                        columns = GridCells.Fixed(2),
                        contentPadding = PaddingValues(16.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp),
                        horizontalArrangement = Arrangement.spacedBy(16.dp),
                        modifier = Modifier.fillMaxSize()
                    ) {
                        items(
                            count = characters.itemCount,
                            key = characters.itemKey { it.id }
                        ) { index ->
                            val character = characters[index]
                            if (character != null) {
                                CharacterCard(
                                    character = character,
                                    onClick = {
                                        selectedCharacter = character
                                        showmodal = true
                                    }
                                )
                            }
                        }
                        // APPEND LOADING
                        if (characters.loadState.append is LoadState.Loading) {
                            item(span = { GridItemSpan(2) }) {
                                Box(
                                    modifier = Modifier.fillMaxWidth(),
                                    contentAlignment = Alignment.Center
                                ) {

                                    CircularProgressIndicator(
                                        modifier = Modifier.size(30.dp)
                                    )
                                }
                            }
                        }
                        // APPEND ERROR
                        if (appendState is LoadState.Error) {

                            val error = appendState.error

                            item(span = { GridItemSpan(2) }) {

                                Column(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(16.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally
                                ) {

                                    Text(
                                        text = if (
                                            error is HttpException && error.code() == 429
                                        ) {
                                            "Too many requests"
                                        } else {
                                            "Error loading more characters"
                                        }
                                    )

                                    Spacer(modifier = Modifier.height(12.dp))

                                    Button(
                                        onClick = {
                                            characters.retry()
                                        }
                                    ) {
                                        Text("Load more")
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        if (showmodal && selectedCharacter != null) {
            ModalBottomSheet(
                onDismissRequest = { showmodal = false },
                sheetState = modalState,
                containerColor = Color(0xFF1E2831), // fondo oscuro
                scrimColor = Color.Black.copy(alpha = 0.7f) // El oscurecimiento del fondo
            ) {
                CharacterDetailModal(
                    character = selectedCharacter!!,
                    sheetState,
                    onDismiss = { showmodal = false })
            }
        }
    }
}

@Composable
fun CharacterCard(
    character: CharacterModel,
    onClick: () -> Unit,
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        shape = RoundedCornerShape(8.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
    ) {
        Column {
            Box {
                AsyncImage(
                    model = ImageRequest.Builder(LocalContext.current)
                        .data(character.imageUrl)
                        .crossfade(true)
                        .build(),
                    contentDescription = character.name,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(260.dp)
                        .background(Color.Gray)
                )
                StatusIndicator(
                    status = character.status.name,
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(8.dp)
                )
            }

            Column(modifier = Modifier.padding(12.dp)) {
                Text(
                    text = character.name,
                    style = MaterialTheme.typography.labelLarge,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    fontFamily = SpaceGrotesk,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "${character.species} • ${character.gender}",
                    style = MaterialTheme.typography.bodySmall,
                )
            }
        }
    }
}

