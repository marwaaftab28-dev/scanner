package com.example.scanner.di
import com.example.scanner.presentation.ui.dashboard.history.HistoryViewModel
import com.example.scanner.presentation.ui.splash.SplashViewModel
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module
val appModule = module {
    viewModel { SplashViewModel() }
    viewModel { HistoryViewModel(get()) }
}
