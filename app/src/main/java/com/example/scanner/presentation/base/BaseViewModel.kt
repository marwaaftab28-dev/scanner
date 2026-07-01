package com.example.scanner.presentation.base
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.scanner.presentation.navigation.NavigationAction
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.plus
abstract class BaseViewModel : ViewModel() {
    private val _baseUIEvents = MutableSharedFlow<BaseViewModelEvents>()
    val baseUIEvents = _baseUIEvents.asSharedFlow()
    protected fun showError(msg: String) {
        viewModelScope.launch {
            hideLoader()
            _baseUIEvents.emit(BaseViewModelEvents.ShowError(msg))
        }
    }
    protected fun showLoader() {
        viewModelScope.launch {
            _baseUIEvents.emit(BaseViewModelEvents.ShowLoader(true))
        }
    }
    protected fun hideLoader() {
        viewModelScope.launch {
            _baseUIEvents.emit(BaseViewModelEvents.ShowLoader(false))
        }
    }
    protected fun showToast(msg: String) {
        viewModelScope.launch {
            _baseUIEvents.emit(BaseViewModelEvents.ShowToast(msg))
        }
    }
    protected fun navigate(route: NavigationAction) {
        hideLoader()
        CoroutineScope(Dispatchers.Main).launch {
            _baseUIEvents.emit(BaseViewModelEvents.Navigate(route))
        }
    }
    protected fun navigateBack() {
        navigate(NavigationAction.PopBackStack)
    }
    sealed class BaseViewModelEvents {
        data class Navigate(val route: NavigationAction) : BaseViewModelEvents()
        data class ShowError(val msg: String) : BaseViewModelEvents()
        data class ShowToast(val msg: String) : BaseViewModelEvents()
        data class ShowLoader(val show: Boolean) : BaseViewModelEvents()
    }
}