package com.example.scanner.presentation.ui.dashboard.settings
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import androidx.lifecycle.viewModelScope
class SettingsViewModel : ViewModel() {
    private val _state = MutableStateFlow(SettingsState())
    val state = _state.asStateFlow()
    private val _effect = MutableSharedFlow<SettingsEffect>()
    val effect = _effect.asSharedFlow()
    fun onIntent(intent: SettingsIntent) {
        when (intent) {
            is SettingsIntent.ToggleVibrate -> {
                _state.update {
                    it.copy(
                        vibrateEnabled = intent.enabled
                    )
                }

            }
            is SettingsIntent.ToggleBeep -> {
                _state.update {
                    it.copy(
                        beepEnabled = intent.enabled
                    )
                }
            }
            SettingsIntent.RateUs -> {
                viewModelScope.launch {
                    _effect.emit(
                        SettingsEffect.OpenUrl(
                            "PLAY_STORE"
                        )
                    )
                }
            }
            SettingsIntent.PrivacyPolicy -> {
                viewModelScope.launch {
                    _effect.emit(
                        SettingsEffect.OpenUrl(
                            "https://yourprivacypolicyurl.com"
                        )
                    )

                }
            }
            SettingsIntent.ShareApp -> {
                viewModelScope.launch {
                    _effect.emit(
                        SettingsEffect.ShareApplication
                    )

                }
            }
        }
    }
}