package com.sebas.rickmorty.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun StatusChip(
    label: String,
    dotColor: Color,
    accentColor: Color,
    isSelected: Boolean,
    onClick: () -> Unit
) {

    val borderColor =
        if (isSelected) accentColor.copy(alpha = 0.9f)
        else Color.Gray.copy(alpha = 0.3f)

    val textColor =
        if (isSelected) accentColor
        else Color.LightGray

    val glowColor =
        if (isSelected) accentColor.copy(alpha = 0.7f)
        else Color.Transparent

    Box(
        modifier = Modifier

            // Glow SOLO cuando está seleccionado
            .shadow(
                elevation = if (isSelected) 8.dp else 0.dp,
                shape = RoundedCornerShape(50),
                ambientColor = glowColor,
                spotColor = glowColor
            )

            .clip(RoundedCornerShape(50))

            .background(
                if (isSelected)
                    Color(0xFF262B33)
                else
                    Color(0xFF1B1E24)
            )

            .border(
                width = 1.5.dp,
                color = borderColor,
                shape = RoundedCornerShape(50)
            )

            .clickable { onClick() }

            .padding(horizontal = 12.dp, vertical = 6.dp)
    ) {

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {

            // Dot
            Box(
                modifier = Modifier
                    .size(8.dp)

                    // Glow del punto SOLO seleccionado
                    .shadow(
                        elevation = if (isSelected) 10.dp else 0.dp,
                        shape = CircleShape,
                        ambientColor = dotColor,
                        spotColor = dotColor
                    )

                    .background(
                        if (isSelected)
                            dotColor
                        else
                            dotColor.copy(alpha = 0.5f),
                        CircleShape
                    )
            )

            Text(
                text = label,
                color = textColor,
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium
            )
        }
    }
}