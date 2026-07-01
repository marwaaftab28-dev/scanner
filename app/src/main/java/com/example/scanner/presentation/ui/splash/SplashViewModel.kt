package com.example.scanner.presentation.ui.splash

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.viewModelScope
import com.example.scanner.presentation.base.BaseViewModel
import com.example.scanner.presentation.navigation.NavigationAction
import com.example.scanner.presentation.navigation.Screen
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class SplashViewModel : BaseViewModel() {

    var state by mutableStateOf(SplashState())
        private set

    fun onIntent(intent: SplashIntent) {
        when (intent) {
            is SplashIntent.StartSplash -> {
                viewModelScope.launch {
                    delay(2000)
                    navigate(
                        NavigationAction.NavigateTo(
                            route = Screen.Onboarding.route,
                            clearBackStack = true
                        )
                    )
                }
            }
        }
    }
}