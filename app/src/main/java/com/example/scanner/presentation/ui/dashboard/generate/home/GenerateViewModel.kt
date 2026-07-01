package com.example.scanner.presentation.ui.dashboard.generate.home
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
class GenerateViewModel : ViewModel() {
    private val _state = MutableStateFlow(GenerateState())
    val state = _state.asStateFlow()
    private val _effect = MutableSharedFlow<GenerateEffect>()
    val effect = _effect.asSharedFlow()
    fun onIntent(intent: GenerateIntent) {
        when (intent) {
            is GenerateIntent.OnItemClick -> {
                viewModelScope.launch {
                    _effect.emit(GenerateEffect.NavigateToForm(intent.label))
                }
            }
            is GenerateIntent.OnSettingsClick -> {
                viewModelScope.launch {
                    _effect.emit(GenerateEffect.NavigateToSettings)
                }
            }
        }
    }
}