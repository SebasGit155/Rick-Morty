package com.sebas.rickmorty.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.dp

@Composable
fun StatusIndicator(status: String, modifier: Modifier = Modifier) {
    val neonColor = when (status) {
        "Alive" -> MaterialTheme.colorScheme.primary
        "Dead" -> MaterialTheme.colorScheme.tertiary
        else -> MaterialTheme.colorScheme.onSurface
    }

    Box(
        modifier = modifier
            .size(32.dp)
            .drawBehind {
                val center = Offset(size.width / 2, size.height / 2)

                //anillo exterior
                drawCircle(
                    color = neonColor.copy(alpha = 0.3f),
                    radius = (size.width / 2) - 2.dp.toPx(),
                    center = center,
                    style = Stroke(width = 3.dp.toPx())
                )
            },
        contentAlignment = Alignment.Center
    ) {
        //círculo negro interno
        Box(
            modifier = Modifier
                .size(28.dp)
                .clip(CircleShape)
                .background(Color.Black.copy(alpha = 0.6f)),
            contentAlignment = Alignment.Center
        ) {
            // 4. El punto de luz central
            Box(
                modifier = Modifier
                    .size(13.dp)
                    .clip(CircleShape)
                    .background(neonColor)
            )
        }
    }
}


@Composable
fun StatusFiltersSection(
    selectedStatus: String?,
    onStatusSelected: (String?) -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            text = "Status:",
            style = MaterialTheme.typography.bodySmall
        )
        StatusChip(
            label = "Alive",
            dotColor = MaterialTheme.colorScheme.primary,
            accentColor = MaterialTheme.colorScheme.primary,
            isSelected = selectedStatus == "Alive",
            onClick = {
                onStatusSelected(
                    if (selectedStatus == "Alive") null else "Alive"
                )
            }
        )
        StatusChip(
            label = "Dead",
            dotColor = MaterialTheme.colorScheme.tertiary,
            accentColor = MaterialTheme.colorScheme.tertiary,
            isSelected = selectedStatus == "Dead",
            onClick = { onStatusSelected(if (selectedStatus == "Dead") null else "Dead") }
        )
        StatusChip(
            label = "unknown",
            dotColor = MaterialTheme.colorScheme.onSurface,
            accentColor = Color.White,
            isSelected = selectedStatus == "unknown",
            onClick = { onStatusSelected(if (selectedStatus == "unknown") null else "unknown") }
        )
    }
}