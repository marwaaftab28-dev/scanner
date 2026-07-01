package com.example.scanner.domain.model

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.ui.graphics.vector.ImageVector

enum class QrType(val title: String) {
    TEXT("Text"),
    WEBSITE("Website"),
    WIFI("Wi-Fi"),
    EVENT("Event"),
    CONTACT("Contact"),
    BUSINESS("Business"),
    WHATSAPP("WhatsApp"),
    TWITTER("Twitter"),
    EMAIL("Email"),
    INSTAGRAM("Instagram"),
    PHONE("Phone")
}
