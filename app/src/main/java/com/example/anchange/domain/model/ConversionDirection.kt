package com.example.anchange.domain.model

enum class ConversionDirection {
    FOREIGN_TO_VES,
    VES_TO_FOREIGN;

    fun toggle(): ConversionDirection = when (this) {
        FOREIGN_TO_VES -> VES_TO_FOREIGN
        VES_TO_FOREIGN -> FOREIGN_TO_VES
    }
}
