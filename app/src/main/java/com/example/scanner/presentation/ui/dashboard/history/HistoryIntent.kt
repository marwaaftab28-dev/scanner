package com.example.scanner.presentation.ui.dashboard.history
import com.example.scanner.data.local.HistoryEntity

sealed class HistoryIntent {
    object LoadHistory : HistoryIntent()
    data class DeleteItem(
        val item: HistoryEntity
    ) : HistoryIntent()
    object ClearAll : HistoryIntent()
    data class ChangeTab(
        val tab: HistoryTab
    ) : HistoryIntent()
}