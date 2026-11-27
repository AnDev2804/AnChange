package com.example.anchange.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.anchange.domain.model.ConversionDirection
import com.example.anchange.domain.model.CurrencyType
import com.example.anchange.domain.usecase.CalculateExchangeUseCase
import com.example.anchange.domain.usecase.GetRatesUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class CalculatorViewModel(
    private val getRatesUseCase: GetRatesUseCase,
    private val calculateExchangeUseCase: CalculateExchangeUseCase = CalculateExchangeUseCase()
) : ViewModel() {

    private val _uiState = MutableStateFlow(CalculatorUiState())
    val uiState: StateFlow<CalculatorUiState> = _uiState.asStateFlow()

    init {
        loadRates(forceRefresh = false)
    }

    fun loadRates(forceRefresh: Boolean = false) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorMessage = null) }
            val result = getRatesUseCase(forceRefresh)

            result.onSuccess { ratesList ->
                val isCached = ratesList.any { it.isFromCache }
                val lastUpdated = ratesList.firstOrNull()?.lastUpdated ?: ""

                _uiState.update { current ->
                    current.copy(
                        rates = ratesList,
                        isLoading = false,
                        isOfflineMode = isCached,
                        lastSyncTime = lastUpdated,
                        errorMessage = null
                    )
                }
                recalculate()
            }.onFailure { error ->
                _uiState.update { current ->
                    current.copy(
                        isLoading = false,
                        errorMessage = error.localizedMessage ?: "Error al obtener tasas"
                    )
                }
                recalculate()
            }
        }
    }

    fun onInputAmountChanged(newText: String) {
        // Sanitize: allow numbers, single decimal dot or comma
        val sanitized = newText.replace(',', '.')
        if (sanitized.isEmpty() || sanitized.matches(Regex("""^\d*(\.\d{0,4})?$"""))) {
            _uiState.update { it.copy(inputAmountText = newText) }
            recalculate()
        }
    }

    fun onCurrencySelected(currencyType: CurrencyType) {
        if (_uiState.value.selectedCurrency != currencyType) {
            _uiState.update { it.copy(selectedCurrency = currencyType) }
            recalculate()
        }
    }

    fun onToggleDirection() {
        _uiState.update { current ->
            current.copy(direction = current.direction.toggle())
        }
        recalculate()
    }

    fun onPresetSelected(presetAmount: Double) {
        val formatted = if (presetAmount % 1.0 == 0.0) {
            presetAmount.toInt().toString()
        } else {
            presetAmount.toString()
        }
        _uiState.update { it.copy(inputAmountText = formatted) }
        recalculate()
    }

    fun onQuickAddAmount(additionalAmount: Double) {
        val currentAmount = _uiState.value.inputAmountText.replace(',', '.').toDoubleOrNull() ?: 0.0
        val newAmount = currentAmount + additionalAmount
        val formatted = if (newAmount % 1.0 == 0.0) {
            newAmount.toInt().toString()
        } else {
            String.format(java.util.Locale.US, "%.2f", newAmount)
        }
        _uiState.update { it.copy(inputAmountText = formatted) }
        recalculate()
    }

    fun clearInput() {
        _uiState.update { it.copy(inputAmountText = "") }
        recalculate()
    }

    fun onCopySuccess() {
        _uiState.update { it.copy(copiedToClipboard = true) }
    }

    fun resetCopyState() {
        _uiState.update { it.copy(copiedToClipboard = false) }
    }

    private fun recalculate() {
        val state = _uiState.value
        val amount = state.inputAmountText.replace(',', '.').toDoubleOrNull() ?: 0.0
        val currentRate = state.currentRate?.rate ?: 0.0

        val result = calculateExchangeUseCase(
            amount = amount,
            rate = currentRate,
            direction = state.direction,
            currencyType = state.selectedCurrency
        )

        _uiState.update { it.copy(conversionResult = result) }
    }

    class Factory(
        private val getRatesUseCase: GetRatesUseCase,
        private val calculateExchangeUseCase: CalculateExchangeUseCase = CalculateExchangeUseCase()
    ) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            if (modelClass.isAssignableFrom(CalculatorViewModel::class.java)) {
                return CalculatorViewModel(getRatesUseCase, calculateExchangeUseCase) as T
            }
            throw IllegalArgumentException("Unknown ViewModel class")
        }
    }
}
