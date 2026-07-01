package com.example.scanner.presentation.ui.dashboard.history

sealed class HistoryEffect {
    data class ShowMessage(
        val message: String
    ) : HistoryEffect()
}