package com.example.anchange.presentation.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.anchange.core.designsystem.theme.AnChangeTheme
import com.example.anchange.domain.model.ConversionDirection
import com.example.anchange.domain.model.CurrencyType

@Composable
fun QuickAmountChips(
    direction: ConversionDirection,
    currencyType: CurrencyType,
    onAddAmount: (Double) -> Unit,
    modifier: Modifier = Modifier
) {
    val scrollState = rememberScrollState()

    // Preset increments based on currency direction to reduce decision time (Hick's Law)
    val presets = if (direction == ConversionDirection.FOREIGN_TO_VES) {
        listOf(
            5.0 to "+5 ${currencyType.symbol}",
            10.0 to "+10 ${currencyType.symbol}",
            20.0 to "+20 ${currencyType.symbol}",
            50.0 to "+50 ${currencyType.symbol}",
            100.0 to "+100 ${currencyType.symbol}"
        )
    } else {
        listOf(
            100.0 to "+100 Bs.",
            500.0 to "+500 Bs.",
            1000.0 to "+1.000 Bs.",
            5000.0 to "+5.000 Bs.",
            10000.0 to "+10.000 Bs."
        )
    }

    Row(
        modifier = modifier
            .fillMaxWidth()
            .horizontalScroll(scrollState),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        presets.forEach { (amount, label) ->
            Box(
                modifier = Modifier
                    .clip(AnChangeTheme.shapes.chip)
                    .background(AnChangeTheme.colors.surfaceVariant)
                    .border(
                        width = 1.dp,
                        color = AnChangeTheme.colors.outlineVariant,
                        shape = AnChangeTheme.shapes.chip
                    )
                    .clickable { onAddAmount(amount) }
                    .padding(horizontal = 12.dp, vertical = 6.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = label,
                    style = AnChangeTheme.typography.labelSmall,
                    fontWeight = FontWeight.SemiBold,
                    color = AnChangeTheme.colors.onSurface
                )
            }
        }
    }
}
