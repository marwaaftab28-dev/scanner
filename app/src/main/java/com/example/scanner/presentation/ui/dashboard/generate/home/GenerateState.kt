package com.example.scanner.presentation.ui.dashboard.generate.home
import com.example.scanner.presentation.generate.QrType
import com.example.scanner.presentation.generate.getQrTypes
data class GenerateState(
    val qrTypes: List<QrType> = getQrTypes(),
    val isLoading: Boolean = false
)
