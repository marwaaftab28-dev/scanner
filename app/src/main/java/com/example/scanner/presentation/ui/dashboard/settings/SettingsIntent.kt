package com.example.scanner.presentation.ui.dashboard.settings
sealed class SettingsIntent {
    data class ToggleVibrate(
        val enabled: Boolean
    ) : SettingsIntent()
    data class ToggleBeep(
        val enabled: Boolean
    ) : SettingsIntent()
    object RateUs : SettingsIntent()
    object ShareApp : SettingsIntent()
    object PrivacyPolicy : SettingsIntent()
}