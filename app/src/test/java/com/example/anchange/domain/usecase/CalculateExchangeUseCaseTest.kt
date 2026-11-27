package com.example.anchange.domain.usecase

import com.example.anchange.domain.model.ConversionDirection
import com.example.anchange.domain.model.CurrencyType
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

class CalculateExchangeUseCaseTest {

    private lateinit var useCase: CalculateExchangeUseCase

    @Before
    fun setUp() {
        useCase = CalculateExchangeUseCase()
    }

    @Test
    fun calculate_foreignToVes_correctMultiplication() {
        val result = useCase(
            amount = 100.0,
            rate = 924.35,
            direction = ConversionDirection.FOREIGN_TO_VES,
            currencyType = CurrencyType.USD_BCV
        )

        assertEquals(92435.0, result.outputAmount, 0.001)
        assertTrue(result.formattedOutput.contains("92.435,00"))
        assertTrue(result.formattedOutput.contains("Bs."))
    }

    @Test
    fun calculate_vesToForeign_correctDivision() {
        val result = useCase(
            amount = 92435.0,
            rate = 924.35,
            direction = ConversionDirection.VES_TO_FOREIGN,
            currencyType = CurrencyType.USD_BCV
        )

        assertEquals(100.0, result.outputAmount, 0.001)
        assertTrue(result.formattedOutput.contains("100.00"))
        assertTrue(result.formattedOutput.contains("$"))
    }

    @Test
    fun calculate_zeroAmount_returnsZeroFormatted() {
        val result = useCase(
            amount = 0.0,
            rate = 924.35,
            direction = ConversionDirection.FOREIGN_TO_VES,
            currencyType = CurrencyType.USD_BCV
        )

        assertEquals(0.0, result.outputAmount, 0.001)
        assertTrue(result.formattedOutput.contains("0,00"))
    }

    @Test
    fun direction_toggle_switchesCorrectly() {
        assertEquals(ConversionDirection.VES_TO_FOREIGN, ConversionDirection.FOREIGN_TO_VES.toggle())
        assertEquals(ConversionDirection.FOREIGN_TO_VES, ConversionDirection.VES_TO_FOREIGN.toggle())
    }
}
