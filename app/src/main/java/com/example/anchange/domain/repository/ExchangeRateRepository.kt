package com.example.anchange.domain.repository

import com.example.anchange.domain.model.ExchangeRate

interface ExchangeRateRepository {
    suspend fun getExchangeRates(forceRefresh: Boolean = false): Result<List<ExchangeRate>>
    suspend fun getCachedRates(): List<ExchangeRate>?
}
