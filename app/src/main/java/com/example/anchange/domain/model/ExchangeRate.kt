package com.example.anchange.domain.model

data class ExchangeRate(
    val currencyType: CurrencyType,
    val rate: Double,
    val lastUpdated: String,
    val isFromCache: Boolean = false,
    val timestamp: Long = System.currentTimeMillis()
)
