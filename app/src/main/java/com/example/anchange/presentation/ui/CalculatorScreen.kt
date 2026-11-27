package com.example.anchange.presentation.ui

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.anchange.core.designsystem.icon.FeatherIcons
import com.example.anchange.core.designsystem.theme.AnChangeTheme
import com.example.anchange.domain.model.CurrencyType
import com.example.anchange.domain.model.ExchangeRate
import com.example.anchange.presentation.ui.components.CalculatorTopBar
import com.example.anchange.presentation.ui.components.ConversionCard
import com.example.anchange.presentation.ui.components.CurrencySelector
import com.example.anchange.presentation.ui.components.DirectionToggle
import com.example.anchange.presentation.ui.components.OfflineBanner
import com.example.anchange.presentation.viewmodel.CalculatorViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import java.text.DecimalFormat
import java.text.DecimalFormatSymbols
import java.util.Locale

@Composable
fun CalculatorScreen(
    viewModel: CalculatorViewModel,
    modifier: Modifier = Modifier
) {
    val uiState by viewModel.uiState.collectAsState()
    val context = LocalContext.current
    val coroutineScope = rememberCoroutineScope()
    val scrollState = rememberScrollState()

    // Handle copy state reset
    LaunchedEffect(uiState.copiedToClipboard) {
        if (uiState.copiedToClipboard) {
            delay(2000)
            viewModel.resetCopyState()
        }
    }

    Scaffold(
        modifier = modifier
            .fillMaxSize()
            .statusBarsPadding(),
        containerColor = AnChangeTheme.colors.background,
        topBar = {
            CalculatorTopBar(
                isLoading = uiState.isLoading,
                onRefresh = { viewModel.loadRates(forceRefresh = true) }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(scrollState),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Offline Notification Banner
            if (uiState.isOfflineMode) {
                Box(
                    modifier = Modifier.padding(
                        horizontal = AnChangeTheme.spacing.lg,
                        vertical = AnChangeTheme.spacing.xs
                    )
                ) {
                    OfflineBanner(
                        lastSyncTime = uiState.lastSyncTime,
                        onRetry = { viewModel.loadRates(forceRefresh = true) }
                    )
                }
                Spacer(modifier = Modifier.height(AnChangeTheme.spacing.sm))
            }

            // Currency Selection Pills (Hick's Law: clear, constrained options with rates right there)
            CurrencySelector(
                selectedCurrency = uiState.selectedCurrency,
                rates = uiState.rates,
                onSelect = { viewModel.onCurrencySelected(it) }
            )

            Spacer(modifier = Modifier.height(AnChangeTheme.spacing.md))

            // Direction Swap Toggle (Central, prominent, frictionless)
            DirectionToggle(
                direction = uiState.direction,
                currencyType = uiState.selectedCurrency,
                onToggle = { viewModel.onToggleDirection() }
            )

            Spacer(modifier = Modifier.height(AnChangeTheme.spacing.md))

            // Main Interactive Conversion Card
            Box(
                modifier = Modifier.padding(horizontal = AnChangeTheme.spacing.lg)
            ) {
                ConversionCard(
                    inputAmountText = uiState.inputAmountText,
                    onInputAmountChange = { viewModel.onInputAmountChanged(it) },
                    onClearInput = { viewModel.clearInput() },
                    conversionResult = uiState.conversionResult,
                    direction = uiState.direction,
                    currencyType = uiState.selectedCurrency,
                    onCopyResult = { textToCopy ->
                        val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                        val clip = ClipData.newPlainText("Monto Calculado", textToCopy)
                        clipboard.setPrimaryClip(clip)
                        viewModel.onCopySuccess()
                        Toast.makeText(context, "Monto copiado al portapapeles", Toast.LENGTH_SHORT).show()
                    },
                    copied = uiState.copiedToClipboard
                )
            }

            Spacer(modifier = Modifier.height(AnChangeTheme.spacing.xl))

            // Summary Rates Grid (All rates at a glance to reduce screen hopping)
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = AnChangeTheme.spacing.lg)
            ) {
                RatesSummaryCard(rates = uiState.rates)
            }

            Spacer(modifier = Modifier.height(AnChangeTheme.spacing.xxl))
        }
    }
}

@Composable
private fun RatesSummaryCard(
    rates: List<ExchangeRate>,
    modifier: Modifier = Modifier
) {
    val rateFormatter = DecimalFormat("#,##0.00", DecimalFormatSymbols(Locale.GERMANY).apply {
        groupingSeparator = '.'
        decimalSeparator = ','
    })

    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(AnChangeTheme.shapes.card)
            .background(AnChangeTheme.colors.surface)
            .border(
                width = 1.dp,
                color = AnChangeTheme.colors.cardBorder,
                shape = AnChangeTheme.shapes.card
            )
            .padding(AnChangeTheme.spacing.lg)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = FeatherIcons.TrendingUp,
                contentDescription = null,
                tint = if (AnChangeTheme.colors.isDark) AnChangeTheme.colors.primaryAccent else AnChangeTheme.colors.primary,
                modifier = Modifier.size(16.dp)
            )
            Spacer(modifier = Modifier.width(AnChangeTheme.spacing.sm))
            Text(
                text = "Resumen del Mercado",
                style = AnChangeTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold,
                color = AnChangeTheme.colors.onSurface
            )
        }

        Spacer(modifier = Modifier.height(AnChangeTheme.spacing.md))

        rates.forEach { rate ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 6.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(text = rate.currencyType.emoji, fontSize = 14.sp)
                    Spacer(modifier = Modifier.width(8.dp))
                    Column {
                        Text(
                            text = rate.currencyType.displayName,
                            style = AnChangeTheme.typography.bodyMedium,
                            fontWeight = FontWeight.Medium,
                            color = AnChangeTheme.colors.onSurface
                        )
                        Text(
                            text = rate.currencyType.sourceName,
                            style = AnChangeTheme.typography.bodySmall,
                            color = AnChangeTheme.colors.onSurfaceVariant
                        )
                    }
                }

                Text(
                    text = "${rateFormatter.format(rate.rate)} Bs.",
                    style = AnChangeTheme.typography.bodyMedium,
                    fontWeight = FontWeight.Bold,
                    color = if (AnChangeTheme.colors.isDark) AnChangeTheme.colors.primaryAccent else AnChangeTheme.colors.primary
                )
            }
        }
    }
}
