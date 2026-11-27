package com.example.anchange.data.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.anchange.domain.model.CurrencyType
import com.example.anchange.domain.model.ExchangeRate
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.serialization.Serializable
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "exchange_rate_cache")

@Serializable
data class CachedRateItemDto(
    val currencyTypeCode: String,
    val rate: Double,
    val lastUpdated: String,
    val timestamp: Long
)

class ExchangeRateLocalDataSource(
    private val context: Context
) {
    companion object {
        private val KEY_CACHED_RATES = stringPreferencesKey("key_cached_rates_json")
    }

    private val json = Json {
        ignoreUnknownKeys = true
        isLenient = true
    }

    suspend fun saveRates(rates: List<ExchangeRate>) {
        val dtos = rates.map { rate ->
            CachedRateItemDto(
                currencyTypeCode = rate.currencyType.name,
                rate = rate.rate,
                lastUpdated = rate.lastUpdated,
                timestamp = rate.timestamp
            )
        }
        val serialized = json.encodeToString(dtos)
        context.dataStore.edit { preferences ->
            preferences[KEY_CACHED_RATES] = serialized
        }
    }

    suspend fun getCachedRates(): List<ExchangeRate>? {
        return try {
            val jsonString = context.dataStore.data.map { preferences ->
                preferences[KEY_CACHED_RATES]
            }.first() ?: return null

            val dtos: List<CachedRateItemDto> = json.decodeFromString(jsonString)
            if (dtos.isEmpty()) return null

            dtos.mapNotNull { dto ->
                try {
                    val type = CurrencyType.valueOf(dto.currencyTypeCode)
                    ExchangeRate(
                        currencyType = type,
                        rate = dto.rate,
                        lastUpdated = dto.lastUpdated,
                        isFromCache = true,
                        timestamp = dto.timestamp
                    )
                } catch (e: Exception) {
                    null
                }
            }
        } catch (e: Exception) {
            null
        }
    }
}
