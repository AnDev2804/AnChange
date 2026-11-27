package com.example.anchange.domain.usecase

import com.example.anchange.domain.model.ConversionDirection
import com.example.anchange.domain.model.ConversionResult
import com.example.anchange.domain.model.CurrencyType
import java.text.DecimalFormat
import java.text.DecimalFormatSymbols
import java.util.Locale

class CalculateExchangeUseCase {

    private val vesFormat: DecimalFormat by lazy {
        val symbols = DecimalFormatSymbols(Locale.GERMANY).apply {
            groupingSeparator = '.'
            decimalSeparator = ','
        }
        DecimalFormat("#,##0.00", symbols)
    }

    private val foreignFormat: DecimalFormat by lazy {
        val symbols = DecimalFormatSymbols(Locale.US).apply {
            groupingSeparator = ','
            decimalSeparator = '.'
        }
        DecimalFormat("#,##0.00", symbols)
    }

    operator fun invoke(
        amount: Double,
        rate: Double,
        direction: ConversionDirection,
        currencyType: CurrencyType
    ): ConversionResult {
        if (amount < 0.0 || rate <= 0.0) {
            val emptyOutput = if (direction == ConversionDirection.FOREIGN_TO_VES) "0,00 Bs." else "${currencyType.symbol} 0.00"
            val emptyInput = if (direction == ConversionDirection.FOREIGN_TO_VES) "${currencyType.symbol} 0.00" else "0,00 Bs."
            return ConversionResult(
                inputAmount = 0.0,
                outputAmount = 0.0,
                formattedInput = emptyInput,
                formattedOutput = emptyOutput,
                rateUsed = rate,
                direction = direction,
                currencyType = currencyType,
                rateDescription = "1 ${currencyType.code} = ${vesFormat.format(rate)} Bs."
            )
        }

        val outputAmount = when (direction) {
            ConversionDirection.FOREIGN_TO_VES -> amount * rate
            ConversionDirection.VES_TO_FOREIGN -> amount / rate
        }

        val formattedInput = when (direction) {
            ConversionDirection.FOREIGN_TO_VES -> "${currencyType.symbol} ${foreignFormat.format(amount)}"
            ConversionDirection.VES_TO_FOREIGN -> "${vesFormat.format(amount)} Bs."
        }

        val formattedOutput = when (direction) {
            ConversionDirection.FOREIGN_TO_VES -> "${vesFormat.format(outputAmount)} Bs."
            ConversionDirection.VES_TO_FOREIGN -> "${currencyType.symbol} ${foreignFormat.format(outputAmount)}"
        }

        val rateDescription = "1 ${currencyType.code} = ${vesFormat.format(rate)} Bs."

        return ConversionResult(
            inputAmount = amount,
            outputAmount = outputAmount,
            formattedInput = formattedInput,
            formattedOutput = formattedOutput,
            rateUsed = rate,
            direction = direction,
            currencyType = currencyType,
            rateDescription = rateDescription
        )
    }
}
