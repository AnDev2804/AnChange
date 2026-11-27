package com.example.anchange.domain.model

enum class CurrencyType(
    val code: String,
    val displayName: String,
    val sourceName: String,
    val symbol: String,
    val emoji: String,
    val isOfficial: Boolean
) {
    USD_BCV(
        code = "USD",
        displayName = "Dólar BCV",
        sourceName = "Oficial (BCV)",
        symbol = "$",
        emoji = "🇺🇸",
        isOfficial = true
    ),
    USD_PARALELO(
        code = "USD",
        displayName = "Dólar Paralelo",
        sourceName = "Paralelo",
        symbol = "$",
        emoji = "🇺🇸",
        isOfficial = false
    ),
    EUR_BCV(
        code = "EUR",
        displayName = "Euro BCV",
        sourceName = "Oficial (BCV)",
        symbol = "€",
        emoji = "🇪🇺",
        isOfficial = true
    ),
    EUR_PARALELO(
        code = "EUR",
        displayName = "Euro Paralelo",
        sourceName = "Paralelo",
        symbol = "€",
        emoji = "🇪🇺",
        isOfficial = false
    ),
    USDT_BINANCE(
        code = "USDT",
        displayName = "USDT Binance",
        sourceName = "Binance P2P",
        symbol = "USDT",
        emoji = "🪙",
        isOfficial = false
    )
}
