package com.example.anchange.domain.usecase

import com.example.anchange.domain.model.ExchangeRate
import com.example.anchange.domain.repository.ExchangeRateRepository

class GetRatesUseCase(
    private val repository: ExchangeRateRepository
) {
    suspend operator fun invoke(forceRefresh: Boolean = false): Result<List<ExchangeRate>> {
        return repository.getExchangeRates(forceRefresh)
    }

    suspend fun getCachedRates(): List<ExchangeRate>? {
        return repository.getCachedRates()
    }
}
