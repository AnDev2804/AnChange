package com.example.anchange.presentation.viewmodel

import com.example.anchange.domain.model.ConversionDirection
import com.example.anchange.domain.model.ConversionResult
import com.example.anchange.domain.model.CurrencyType
import com.example.anchange.domain.model.ExchangeRate

data class CalculatorUiState(
    val rates: List<ExchangeRate> = emptyList(),
    val selectedCurrency: CurrencyType = CurrencyType.USD_BCV,
    val direction: ConversionDirection = ConversionDirection.FOREIGN_TO_VES,
    val inputAmountText: String = "1",
    val conversionResult: ConversionResult? = null,
    val isLoading: Boolean = false,
    val isOfflineMode: Boolean = false,
    val lastSyncTime: String = "",
    val errorMessage: String? = null,
    val copiedToClipboard: Boolean = false
) {
    val currentRate: ExchangeRate?
        get() = rates.find { it.currencyType == selectedCurrency }
}
