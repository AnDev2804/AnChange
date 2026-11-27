package com.example.anchange.presentation.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.anchange.core.designsystem.theme.AnChangeTheme
import com.example.anchange.domain.model.CurrencyType
import com.example.anchange.domain.model.ExchangeRate
import java.text.DecimalFormat
import java.text.DecimalFormatSymbols
import java.util.Locale

@Composable
fun CurrencySelector(
    selectedCurrency: CurrencyType,
    rates: List<ExchangeRate>,
    onSelect: (CurrencyType) -> Unit,
    modifier: Modifier = Modifier
) {
    val scrollState = rememberScrollState()
    val rateFormatter = DecimalFormat("#,##0.00", DecimalFormatSymbols(Locale.GERMANY).apply {
        groupingSeparator = '.'
        decimalSeparator = ','
    })

    Row(
        modifier = modifier
            .fillMaxWidth()
            .horizontalScroll(scrollState)
            .padding(horizontal = AnChangeTheme.spacing.lg),
        horizontalArrangement = Arrangement.spacedBy(AnChangeTheme.spacing.sm)
    ) {
        CurrencyType.entries.forEach { currency ->
            val isSelected = currency == selectedCurrency
            val matchingRate = rates.find { it.currencyType == currency }
            val formattedRate = matchingRate?.let { "${rateFormatter.format(it.rate)} Bs." } ?: "---"

            val backgroundColor = if (isSelected) {
                if (AnChangeTheme.colors.isDark) AnChangeTheme.colors.primaryContainer else AnChangeTheme.colors.primary
            } else {
                AnChangeTheme.colors.surfaceVariant
            }

            val contentColor = if (isSelected) {
                if (AnChangeTheme.colors.isDark) AnChangeTheme.colors.onPrimaryContainer else AnChangeTheme.colors.onPrimary
            } else {
                AnChangeTheme.colors.onSurfaceVariant
            }

            val borderColor = if (isSelected) {
                if (AnChangeTheme.colors.isDark) AnChangeTheme.colors.primaryAccent else AnChangeTheme.colors.primary
            } else {
                AnChangeTheme.colors.outlineVariant
            }

            Column(
                modifier = Modifier
                    .clip(AnChangeTheme.shapes.chip)
                    .background(backgroundColor)
                    .border(
                        width = if (isSelected) 1.5.dp else 1.dp,
                        color = borderColor,
                        shape = AnChangeTheme.shapes.chip
                    )
                    .clickable { onSelect(currency) }
                    .padding(horizontal = 14.dp, vertical = 10.dp),
                horizontalAlignment = Alignment.Start
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = currency.emoji,
                        fontSize = 14.sp
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = currency.displayName,
                        style = AnChangeTheme.typography.labelMedium,
                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                        color = contentColor
                    )
                }
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = formattedRate,
                    style = AnChangeTheme.typography.bodySmall,
                    fontWeight = FontWeight.SemiBold,
                    color = if (isSelected) {
                        if (AnChangeTheme.colors.isDark) AnChangeTheme.colors.primaryAccent else AnChangeTheme.colors.onPrimary.copy(alpha = 0.9f)
                    } else {
                        AnChangeTheme.colors.onSurface
                    }
                )
            }
        }
    }
}
