package com.example.scanner.presentation.ui.dashboard.history

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.scanner.data.local.HistoryEntity
import com.example.scanner.domain.repository.HistoryRepository
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
class HistoryViewModel(
    private val repository: HistoryRepository
) : ViewModel() {
    private val _state = MutableStateFlow(HistoryState())
    val state = _state.asStateFlow()
    private val _effect = MutableSharedFlow<HistoryEffect>()
    val effect = _effect.asSharedFlow()
    init {
        onIntent(HistoryIntent.LoadHistory)
    }
    fun onIntent(intent: HistoryIntent) {
        when (intent) {
            HistoryIntent.LoadHistory -> loadHistory()
            is HistoryIntent.DeleteItem -> deleteItem(intent.item)
            HistoryIntent.ClearAll -> clearAll()
            is HistoryIntent.ChangeTab -> {
                _state.update {
                    it.copy(
                        selectedTab = intent.tab
                    )
                }
            }
        }
    }
    private fun loadHistory() {
        viewModelScope.launch {
            combine(
                repository.getScanHistory(),
                repository.getCreateHistory()
            ) { scan, create ->
                HistoryState(
                    scanHistory = scan,
                    createHistory = create,
                    selectedTab = _state.value.selectedTab,
                    isLoading = false
                )
            }.collect {
                _state.value = it
            }
        }
    }
    private fun deleteItem(item: HistoryEntity) {
        viewModelScope.launch {
            repository.delete(item)
            _effect.emit(
                HistoryEffect.ShowMessage(
                    "Deleted Successfully"
                )
            )
        }
    }
    private fun clearAll() {
        viewModelScope.launch {
            repository.deleteAll()
            _effect.emit(
                HistoryEffect.ShowMessage(
                    "History Cleared"
                )
            )
        }
    }
}