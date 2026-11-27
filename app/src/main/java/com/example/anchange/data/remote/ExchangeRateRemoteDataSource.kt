package com.example.anchange.data.remote

import com.example.anchange.data.remote.dto.CriptoYaBinanceDto
import com.example.anchange.data.remote.dto.DolarApiItemDto
import com.example.anchange.domain.model.CurrencyType
import com.example.anchange.domain.model.ExchangeRate
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class ExchangeRateRemoteDataSource(
    private val client: HttpClient = KtorClientProvider.client
) {
    companion object {
        private const val DOLAR_API_URL = "https://ve.dolarapi.com/v1/dolares"
        private const val EURO_API_URL = "https://ve.dolarapi.com/v1/euros"
        private const val CRIPTOYA_BINANCE_USDT_URL = "https://criptoya.com/api/binancep2p/usdt/ves"
    }

    private val displayDateFormat = SimpleDateFormat("dd/MM/yyyy hh:mm a", Locale.getDefault())

    suspend fun fetchRates(): List<ExchangeRate> {
        val rates = mutableListOf<ExchangeRate>()
        val currentTime = System.currentTimeMillis()
        val nowFormatted = displayDateFormat.format(Date(currentTime))

        // 1. Fetch USD Rates
        try {
            val usdList: List<DolarApiItemDto> = client.get(DOLAR_API_URL).body()
            for (item in usdList) {
                val rateValue = item.promedio ?: item.venta ?: item.compra ?: 0.0
                if (rateValue > 0.0) {
                    val formattedDate = formatDate(item.fechaActualizacion) ?: nowFormatted
                    if (item.fuente.equals("oficial", ignoreCase = true)) {
                        rates.add(
                            ExchangeRate(
                                currencyType = CurrencyType.USD_BCV,
                                rate = rateValue,
                                lastUpdated = formattedDate,
                                isFromCache = false,
                                timestamp = currentTime
                            )
                        )
                    } else if (item.fuente.equals("paralelo", ignoreCase = true)) {
                        rates.add(
                            ExchangeRate(
                                currencyType = CurrencyType.USD_PARALELO,
                                rate = rateValue,
                                lastUpdated = formattedDate,
                                isFromCache = false,
                                timestamp = currentTime
                            )
                        )
                    }
                }
            }
        } catch (e: Exception) {
            // Handle or let repository handle fallback
        }

        // 2. Fetch EUR Rates
        try {
            val eurList: List<DolarApiItemDto> = client.get(EURO_API_URL).body()
            for (item in eurList) {
                val rateValue = item.promedio ?: item.venta ?: item.compra ?: 0.0
                if (rateValue > 0.0) {
                    val formattedDate = formatDate(item.fechaActualizacion) ?: nowFormatted
                    if (item.fuente.equals("oficial", ignoreCase = true)) {
                        rates.add(
                            ExchangeRate(
                                currencyType = CurrencyType.EUR_BCV,
                                rate = rateValue,
                                lastUpdated = formattedDate,
                                isFromCache = false,
                                timestamp = currentTime
                            )
                        )
                    } else if (item.fuente.equals("paralelo", ignoreCase = true)) {
                        rates.add(
                            ExchangeRate(
                                currencyType = CurrencyType.EUR_PARALELO,
                                rate = rateValue,
                                lastUpdated = formattedDate,
                                isFromCache = false,
                                timestamp = currentTime
                            )
                        )
                    }
                }
            }
        } catch (e: Exception) {
            // Handled in repository
        }

        // 3. Fetch USDT Rate (Binance P2P via CriptoYa)
        try {
            val usdtData: CriptoYaBinanceDto = client.get(CRIPTOYA_BINANCE_USDT_URL).body()
            val ask = usdtData.ask ?: 0.0
            val bid = usdtData.bid ?: 0.0
            val usdtRate = if (ask > 0.0 && bid > 0.0) {
                (ask + bid) / 2.0
            } else if (ask > 0.0) {
                ask
            } else {
                bid
            }

            if (usdtRate > 0.0) {
                val updated = usdtData.time?.let {
                    displayDateFormat.format(Date(it * 1000L))
                } ?: nowFormatted

                rates.add(
                    ExchangeRate(
                        currencyType = CurrencyType.USDT_BINANCE,
                        rate = usdtRate,
                        lastUpdated = updated,
                        isFromCache = false,
                        timestamp = currentTime
                    )
                )
            }
        } catch (e: Exception) {
            // If USDT endpoint fails, fallback to USD Paralelo if available
            val usdParalelo = rates.find { it.currencyType == CurrencyType.USD_PARALELO }
            if (usdParalelo != null) {
                rates.add(
                    ExchangeRate(
                        currencyType = CurrencyType.USDT_BINANCE,
                        rate = usdParalelo.rate,
                        lastUpdated = "${usdParalelo.lastUpdated} (Ref)",
                        isFromCache = false,
                        timestamp = currentTime
                    )
                )
            }
        }

        if (rates.isEmpty()) {
            throw IllegalStateException("No se pudo obtener ninguna tasa desde la API")
        }

        return rates
    }

    private fun formatDate(isoDate: String?): String? {
        if (isoDate.isNullOrBlank()) return null
        return try {
            val parsedDate = if (isoDate.contains("T")) {
                val cleanIso = isoDate.replace("Z", "+00:00")
                val parser = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.US)
                parser.parse(cleanIso.substring(0, minOf(19, cleanIso.length)))
            } else {
                null
            }
            parsedDate?.let { displayDateFormat.format(it) }
        } catch (e: Exception) {
            null
        }
    }
}
