package com.sebas.rickmorty.ui.characters

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.BottomSheetDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.SheetState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.sebas.rickmorty.R
import com.sebas.rickmorty.domain.model.CharacterModel
import com.sebas.rickmorty.ui.components.InfoCard
import com.sebas.rickmorty.ui.components.StatusIndicator

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CharacterDetailModal(
    character: CharacterModel,
    sheetState: SheetState,
    onDismiss: () -> Unit,
) {
    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = MaterialTheme.colorScheme.surfaceVariant,
        shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp),
        dragHandle = { BottomSheetDefaults.DragHandle(color = MaterialTheme.colorScheme.onSurfaceVariant) }
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 32.dp)
        ) {
            // Botón de Cerrar (Equina superior derecha)
            IconButton(
                onClick = onDismiss,
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(end = 16.dp)
                    .background(MaterialTheme.colorScheme.surface, CircleShape)
                    .size(32.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Close,
                    contentDescription = "Cerrar",
                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.size(18.dp)
                )
            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Spacer(modifier = Modifier.height(16.dp))

                // --- AVATAR CON BRILLO ---
                var colorStatus = Color.Transparent
                if (character.status.toString() == "Alive") {
                    colorStatus = MaterialTheme.colorScheme.primary
                } else if (character.status.toString() == "Dead") {
                    colorStatus = MaterialTheme.colorScheme.tertiary
                } else {
                    colorStatus = MaterialTheme.colorScheme.onSurface
                }
                Box(
                    modifier = Modifier
                        .size(140.dp)
                        .drawBehind {
                            val radius = size.width / 2
                            val gradient = Brush.radialGradient(
                                0.0f to colorStatus.copy(alpha = 0.35f),
                                0.8f to colorStatus.copy(alpha = 0.1f),
                                1.0f to Color.Transparent,
                                center = Offset(radius, radius),
                                radius = radius * 1.2f // Expande el brillo más allá de la imagen
                            )
                            drawCircle(brush = gradient, radius = radius * 1.4f)
                        },
                    contentAlignment = Alignment.Center
                ) {

                    Box(
                        modifier = Modifier
                            .size(126.dp) // Ligeramente más grande que la imagen
                            .clip(CircleShape)
                            .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.8f)) // borde oscuro
                            .border(
                                1.dp,
                                colorStatus.copy(alpha = 0.2f),
                                CircleShape
                            ), // Un pequeño brillo en el filo
                        contentAlignment = Alignment.Center
                    ) {

                        AsyncImage(
                            model = character.imageUrl,
                            contentDescription = character.name,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .size(120.dp)
                                .clip(CircleShape)
                                .background(MaterialTheme.colorScheme.surface)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = character.name,
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(8.dp))

                Surface(
                    color = MaterialTheme.colorScheme.surface,
                    shape = RoundedCornerShape(16.dp),
                    border = BorderStroke(
                        1.dp,
                        MaterialTheme.colorScheme.outline.copy(alpha = 0.5f)
                    )
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        StatusIndicator(status = character.status.toString())
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = character.status.toString(),
                            color = MaterialTheme.colorScheme.onSurface,
                            style = MaterialTheme.typography.labelMedium
                        )
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    InfoCard(
                        modifier = Modifier.weight(1f),
                        icon = R.drawable.species_icon,
                        label = "SPECIES",
                        value = character.species
                    )
                    InfoCard(
                        modifier = Modifier.weight(1f),
                        icon = R.drawable.gender_icon,
                        label = "GENDER",
                        value = character.gender
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                InfoCard(
                    modifier = Modifier.fillMaxWidth(),
                    icon = R.drawable.origin_icon,
                    label = "ORIGIN",
                    value = character.originName
                )

                Spacer(modifier = Modifier.height(12.dp))

                InfoCard(
                    modifier = Modifier.fillMaxWidth(),
                    icon = R.drawable.lastlocation_icon,
                    label = "LAST LOCATION",
                    value = character.locationName
                )

                Spacer(modifier = Modifier.height(48.dp))
                HorizontalDivider(
                    modifier = Modifier.padding(top = 16.dp),
                    color = MaterialTheme.colorScheme.primary.copy(alpha = 0.3f),
                    thickness = 1.dp)
                Spacer(modifier = Modifier.height(32.dp))
            }
        }
    }
}

