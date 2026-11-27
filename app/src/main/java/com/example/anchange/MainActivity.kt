package com.example.anchange

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import com.example.anchange.core.designsystem.theme.AnChangeTheme
import com.example.anchange.data.local.ExchangeRateLocalDataSource
import com.example.anchange.data.remote.ExchangeRateRemoteDataSource
import com.example.anchange.data.repository.ExchangeRateRepositoryImpl
import com.example.anchange.domain.usecase.CalculateExchangeUseCase
import com.example.anchange.domain.usecase.GetRatesUseCase
import com.example.anchange.presentation.ui.CalculatorScreen
import com.example.anchange.presentation.viewmodel.CalculatorViewModel

class MainActivity : ComponentActivity() {

    private val viewModel: CalculatorViewModel by viewModels {
        val remoteDataSource = ExchangeRateRemoteDataSource()
        val localDataSource = ExchangeRateLocalDataSource(applicationContext)
        val repository = ExchangeRateRepositoryImpl(remoteDataSource, localDataSource)
        val getRatesUseCase = GetRatesUseCase(repository)
        val calculateExchangeUseCase = CalculateExchangeUseCase()

        CalculatorViewModel.Factory(getRatesUseCase, calculateExchangeUseCase)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            // AnChangeTheme automatically detects system dark/light mode
            AnChangeTheme {
                CalculatorScreen(viewModel = viewModel)
            }
        }
    }
}
