package com.example.anchange.presentation.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Divider
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.anchange.core.designsystem.icon.FeatherIcons
import com.example.anchange.core.designsystem.theme.AnChangeTheme
import com.example.anchange.domain.model.ConversionDirection
import com.example.anchange.domain.model.ConversionResult
import com.example.anchange.domain.model.CurrencyType

@Composable
fun ConversionCard(
    inputAmountText: String,
    onInputAmountChange: (String) -> Unit,
    onClearInput: () -> Unit,
    conversionResult: ConversionResult?,
    direction: ConversionDirection,
    currencyType: CurrencyType,
    onCopyResult: (String) -> Unit,
    copied: Boolean,
    modifier: Modifier = Modifier
) {
    val focusManager = LocalFocusManager.current

    val inputUnitLabel = if (direction == ConversionDirection.FOREIGN_TO_VES) currencyType.code else "VES"
    val outputUnitLabel = if (direction == ConversionDirection.FOREIGN_TO_VES) "VES" else currencyType.code

    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(AnChangeTheme.shapes.card)
            .background(AnChangeTheme.colors.cardBackground)
            .border(
                width = 1.dp,
                color = AnChangeTheme.colors.cardBorder,
                shape = AnChangeTheme.shapes.card
            )
            .padding(AnChangeTheme.spacing.lg)
    ) {
        // --- INPUT SECTION ---
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Tú tienes ($inputUnitLabel)",
                style = AnChangeTheme.typography.labelMedium,
                color = AnChangeTheme.colors.onSurfaceVariant
            )

            AnimatedVisibility(
                visible = inputAmountText.isNotEmpty(),
                enter = fadeIn(),
                exit = fadeOut()
            ) {
                Text(
                    text = "Borrar",
                    style = AnChangeTheme.typography.labelSmall,
                    color = AnChangeTheme.colors.error,
                    modifier = Modifier.clickable { onClearInput() }
                )
            }
        }

        Spacer(modifier = Modifier.height(AnChangeTheme.spacing.sm))

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = if (direction == ConversionDirection.FOREIGN_TO_VES) currencyType.symbol else "Bs.",
                style = AnChangeTheme.typography.displayMedium,
                fontWeight = FontWeight.Bold,
                color = if (AnChangeTheme.colors.isDark) AnChangeTheme.colors.primaryAccent else AnChangeTheme.colors.primary
            )
            Spacer(modifier = Modifier.width(AnChangeTheme.spacing.sm))

            BasicTextField(
                value = inputAmountText,
                onValueChange = onInputAmountChange,
                modifier = Modifier.weight(1f),
                textStyle = AnChangeTheme.typography.displayMedium.copy(
                    color = AnChangeTheme.colors.onSurface,
                    fontWeight = FontWeight.Bold
                ),
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Decimal,
                    imeAction = ImeAction.Done
                ),
                keyboardActions = KeyboardActions(
                    onDone = { focusManager.clearFocus() }
                ),
                cursorBrush = SolidColor(if (AnChangeTheme.colors.isDark) AnChangeTheme.colors.primaryAccent else AnChangeTheme.colors.primary),
                decorationBox = { innerTextField ->
                    if (inputAmountText.isEmpty()) {
                        Text(
                            text = "0.00",
                            style = AnChangeTheme.typography.displayMedium,
                            fontWeight = FontWeight.Bold,
                            color = AnChangeTheme.colors.onSurfaceVariant.copy(alpha = 0.4f)
                        )
                    }
                    innerTextField()
                }
            )
        }

        Spacer(modifier = Modifier.height(AnChangeTheme.spacing.md))

        // Quick Preset Addition Chips directly under input
        QuickAmountChips(
            direction = direction,
            currencyType = currencyType,
            onAddAmount = { added ->
                val current = inputAmountText.replace(',', '.').toDoubleOrNull() ?: 0.0
                val total = current + added
                val formatted = if (total % 1.0 == 0.0) total.toInt().toString() else String.format(java.util.Locale.US, "%.2f", total)
                onInputAmountChange(formatted)
            }
        )

        Spacer(modifier = Modifier.height(AnChangeTheme.spacing.lg))
        HorizontalDivider(color = AnChangeTheme.colors.outlineVariant, thickness = 1.dp)
        Spacer(modifier = Modifier.height(AnChangeTheme.spacing.lg))

        // --- OUTPUT SECTION ---
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Recibes ($outputUnitLabel)",
                style = AnChangeTheme.typography.labelMedium,
                color = AnChangeTheme.colors.onSurfaceVariant
            )

            // Copy Action Button
            val outputToCopy = conversionResult?.formattedOutput ?: ""
            Row(
                modifier = Modifier
                    .clip(AnChangeTheme.shapes.chip)
                    .background(if (copied) AnChangeTheme.colors.successContainer.copy(alpha = 0.2f) else AnChangeTheme.colors.surfaceVariant)
                    .clickable(enabled = outputToCopy.isNotBlank()) {
                        onCopyResult(outputToCopy)
                    }
                    .padding(horizontal = 10.dp, vertical = 4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = if (copied) FeatherIcons.Check else FeatherIcons.Copy,
                    contentDescription = "Copiar resultado",
                    tint = if (copied) AnChangeTheme.colors.success else AnChangeTheme.colors.onSurfaceVariant,
                    modifier = Modifier.size(14.dp)
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    text = if (copied) "Copiado!" else "Copiar",
                    style = AnChangeTheme.typography.labelSmall,
                    fontWeight = FontWeight.SemiBold,
                    color = if (copied) AnChangeTheme.colors.success else AnChangeTheme.colors.onSurfaceVariant
                )
            }
        }

        Spacer(modifier = Modifier.height(AnChangeTheme.spacing.sm))

        Text(
            text = conversionResult?.formattedOutput ?: "0,00 Bs.",
            style = AnChangeTheme.typography.displayLarge,
            fontWeight = FontWeight.Bold,
            color = if (AnChangeTheme.colors.isDark) AnChangeTheme.colors.primaryAccent else AnChangeTheme.colors.primary,
            fontSize = 32.sp
        )

        Spacer(modifier = Modifier.height(AnChangeTheme.spacing.xs))

        Text(
            text = conversionResult?.rateDescription ?: "",
            style = AnChangeTheme.typography.bodySmall,
            color = AnChangeTheme.colors.onSurfaceVariant
        )
    }
}
