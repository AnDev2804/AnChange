package com.example.anchange.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class CriptoYaBinanceDto(
    val ask: Double? = null,
    val totalAsk: Double? = null,
    val bid: Double? = null,
    val totalBid: Double? = null,
    val time: Long? = null
)
