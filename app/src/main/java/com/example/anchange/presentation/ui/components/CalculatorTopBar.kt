package com.example.anchange.presentation.ui.components

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.anchange.R
import com.example.anchange.core.designsystem.icon.FeatherIcons
import com.example.anchange.core.designsystem.theme.AnChangeTheme

@Composable
fun CalculatorTopBar(
    isLoading: Boolean,
    onRefresh: () -> Unit,
    modifier: Modifier = Modifier
) {
    val infiniteTransition = rememberInfiniteTransition(label = "refresh_spin")
    val rotation by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(1000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "refresh_rotation"
    )

    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = AnChangeTheme.spacing.lg, vertical = AnChangeTheme.spacing.md),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(id = R.drawable.ic_app_logo),
                contentDescription = "AnChange Logo",
                modifier = Modifier
                    .size(36.dp)
                    .clip(RoundedCornerShape(8.dp))
            )
            Spacer(modifier = Modifier.width(AnChangeTheme.spacing.md))
            Column {
                Text(
                    text = "AnChange",
                    style = AnChangeTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = AnChangeTheme.colors.onBackground
                )
                Text(
                    text = "Calculadora de Divisas",
                    style = AnChangeTheme.typography.bodySmall,
                    color = AnChangeTheme.colors.onSurfaceVariant
                )
            }
        }

        IconButton(
            onClick = onRefresh,
            enabled = !isLoading,
            modifier = Modifier
                .clip(CircleShape)
                .background(AnChangeTheme.colors.surfaceVariant)
        ) {
            Icon(
                imageVector = FeatherIcons.RefreshCw,
                contentDescription = "Actualizar tasas",
                tint = if (AnChangeTheme.colors.isDark) AnChangeTheme.colors.primaryAccent else AnChangeTheme.colors.primary,
                modifier = Modifier
                    .size(18.dp)
                    .rotate(if (isLoading) rotation else 0f)
            )
        }
    }
}
