package com.example.scanner.domain.model

data class QrFieldSpec(
    val label: String,
    val hint: String = "",
    val key: String,
    val isMultiLine: Boolean = false,
    val isRequired: Boolean = true
)
