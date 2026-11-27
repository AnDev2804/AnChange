package com.example.anchange.presentation.ui.components

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.anchange.core.designsystem.icon.FeatherIcons
import com.example.anchange.core.designsystem.theme.AnChangeTheme
import com.example.anchange.domain.model.ConversionDirection
import com.example.anchange.domain.model.CurrencyType

@Composable
fun DirectionToggle(
    direction: ConversionDirection,
    currencyType: CurrencyType,
    onToggle: () -> Unit,
    modifier: Modifier = Modifier
) {
    val rotation by animateFloatAsState(
        targetValue = if (direction == ConversionDirection.FOREIGN_TO_VES) 0f else 180f,
        label = "direction_rotation"
    )

    val fromText = if (direction == ConversionDirection.FOREIGN_TO_VES) currencyType.code else "VES"
    val toText = if (direction == ConversionDirection.FOREIGN_TO_VES) "VES" else currencyType.code

    Box(
        modifier = modifier
            .clip(AnChangeTheme.shapes.circle)
            .background(if (AnChangeTheme.colors.isDark) AnChangeTheme.colors.surfaceVariant else AnChangeTheme.colors.primaryContainer)
            .border(
                width = 1.dp,
                color = if (AnChangeTheme.colors.isDark) AnChangeTheme.colors.outline else AnChangeTheme.colors.primary.copy(alpha = 0.2f),
                shape = AnChangeTheme.shapes.circle
            )
            .clickable { onToggle() }
            .padding(horizontal = 16.dp, vertical = 8.dp),
        contentAlignment = Alignment.Center
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Text(
                text = fromText,
                style = AnChangeTheme.typography.labelLarge,
                fontWeight = FontWeight.Bold,
                color = if (AnChangeTheme.colors.isDark) AnChangeTheme.colors.primaryAccent else AnChangeTheme.colors.primary
            )
            Spacer(modifier = Modifier.width(8.dp))
            Icon(
                imageVector = FeatherIcons.ArrowDownUp,
                contentDescription = "Cambiar dirección de conversión",
                tint = if (AnChangeTheme.colors.isDark) AnChangeTheme.colors.primaryAccent else AnChangeTheme.colors.primary,
                modifier = Modifier
                    .size(16.dp)
                    .rotate(rotation)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = toText,
                style = AnChangeTheme.typography.labelLarge,
                fontWeight = FontWeight.Bold,
                color = if (AnChangeTheme.colors.isDark) AnChangeTheme.colors.primaryAccent else AnChangeTheme.colors.primary
            )
        }
    }
}
