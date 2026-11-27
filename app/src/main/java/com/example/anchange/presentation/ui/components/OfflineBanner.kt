package com.example.anchange.presentation.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.anchange.core.designsystem.icon.FeatherIcons
import com.example.anchange.core.designsystem.theme.AnChangeTheme

@Composable
fun OfflineBanner(
    lastSyncTime: String,
    onRetry: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .clip(AnChangeTheme.shapes.card)
            .background(AnChangeTheme.colors.warningContainer.copy(alpha = 0.25f))
            .border(
                width = 1.dp,
                color = AnChangeTheme.colors.warning.copy(alpha = 0.5f),
                shape = AnChangeTheme.shapes.card
            )
            .padding(horizontal = AnChangeTheme.spacing.md, vertical = AnChangeTheme.spacing.sm),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(
            modifier = Modifier.weight(1f),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = FeatherIcons.WifiOff,
                contentDescription = "Sin conexión",
                tint = AnChangeTheme.colors.warning,
                modifier = Modifier.size(20.dp)
            )
            Spacer(modifier = Modifier.width(AnChangeTheme.spacing.sm))
            Column {
                Text(
                    text = "Modo sin conexión",
                    style = AnChangeTheme.typography.labelMedium,
                    fontWeight = FontWeight.Bold,
                    color = AnChangeTheme.colors.onSurface
                )
                if (lastSyncTime.isNotBlank()) {
                    Text(
                        text = "Último valor guardado: $lastSyncTime",
                        style = AnChangeTheme.typography.bodySmall,
                        color = AnChangeTheme.colors.onSurfaceVariant
                    )
                }
            }
        }
        TextButton(
            onClick = onRetry,
            colors = ButtonDefaults.textButtonColors(
                contentColor = AnChangeTheme.colors.warning
            )
        ) {
            Text(
                text = "Reintentar",
                style = AnChangeTheme.typography.labelMedium,
                fontWeight = FontWeight.Bold
            )
        }
    }
}
