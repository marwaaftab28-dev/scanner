package com.example.scanner.presentation.ui.dashboard.generate.home
sealed class GenerateEffect {
    data class NavigateToForm(val label: String) : GenerateEffect()
    object NavigateToSettings : GenerateEffect()
}
