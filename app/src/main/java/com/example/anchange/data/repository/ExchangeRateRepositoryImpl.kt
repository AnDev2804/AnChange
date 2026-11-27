package com.example.anchange.data.repository

import com.example.anchange.data.local.ExchangeRateLocalDataSource
import com.example.anchange.data.remote.ExchangeRateRemoteDataSource
import com.example.anchange.domain.model.CurrencyType
import com.example.anchange.domain.model.ExchangeRate
import com.example.anchange.domain.repository.ExchangeRateRepository

class ExchangeRateRepositoryImpl(
    private val remoteDataSource: ExchangeRateRemoteDataSource,
    private val localDataSource: ExchangeRateLocalDataSource
) : ExchangeRateRepository {

    override suspend fun getExchangeRates(forceRefresh: Boolean): Result<List<ExchangeRate>> {
        return try {
            val remoteRates = remoteDataSource.fetchRates()
            // Save to offline persistent cache
            localDataSource.saveRates(remoteRates)
            Result.success(remoteRates)
        } catch (e: Exception) {
            // Network failure or offline: attempt to return from local cache
            val cached = localDataSource.getCachedRates()
            if (!cached.isNullOrEmpty()) {
                // Ensure all items are flagged as cached
                val markedCached = cached.map { it.copy(isFromCache = true) }
                Result.success(markedCached)
            } else {
                // If no network and no cache exists yet, provide graceful default baseline
                Result.failure(e)
            }
        }
    }

    override suspend fun getCachedRates(): List<ExchangeRate>? {
        return localDataSource.getCachedRates()
    }
}
