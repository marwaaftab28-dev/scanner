package com.example.scanner.presentation.ui.dashboard.history
import com.example.scanner.data.local.HistoryEntity
data class HistoryState(
    val scanHistory: List<HistoryEntity> = emptyList(),
    val createHistory: List<HistoryEntity> = emptyList(),
    val selectedTab: HistoryTab = HistoryTab.SCAN,
    val isLoading: Boolean = false
)
enum class HistoryTab {
    SCAN,
    CREATE
}