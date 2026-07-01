package com.example.scanner.presentation.ui.dashboard.settings

sealed class SettingsEffect {
    data class OpenUrl(
        val url: String
    ) : SettingsEffect()
    object ShareApplication : SettingsEffect()

}