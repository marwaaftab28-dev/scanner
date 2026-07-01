package com.example.scanner.presentation.ui.dashboard.generate.home
sealed class GenerateIntent {
    data class OnItemClick(val label: String) : GenerateIntent()
    object OnSettingsClick : GenerateIntent()
}
