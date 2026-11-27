package com.example.anchange.domain.model

data class ConversionResult(
    val inputAmount: Double,
    val outputAmount: Double,
    val formattedInput: String,
    val formattedOutput: String,
    val rateUsed: Double,
    val direction: ConversionDirection,
    val currencyType: CurrencyType,
    val rateDescription: String
)
