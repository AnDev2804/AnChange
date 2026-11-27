package com.example.anchange.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class DolarApiItemDto(
    val moneda: String? = null,
    val fuente: String? = null,
    val nombre: String? = null,
    val compra: Double? = null,
    val venta: Double? = null,
    val promedio: Double? = null,
    val fechaActualizacion: String? = null
)
