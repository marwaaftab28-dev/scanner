package com.example.scanner.domain.model

data class HistoryItem(
    val id: Long = 0,
    val type: QrType,
    val title: String,
    val content: String,
    val createdAt: Long = System.currentTimeMillis()
)