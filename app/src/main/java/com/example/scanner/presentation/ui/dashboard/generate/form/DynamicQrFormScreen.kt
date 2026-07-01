package com.example.scanner.presentation.ui.dashboard.generate.form
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Chat
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import com.example.scanner.domain.model.QrType
import com.example.scanner.domain.model.QrTypeConfig
import com.example.scanner.presentation.base.*
import com.example.scanner.theme.BackgroundDark
@Composable
fun DynamicQrFormScreen(
    qrType: QrType,
    onBackClick: () -> Unit,
    onGenerateClick: (Map<String, String>) -> Unit
) {
    val fields = QrTypeConfig.config[qrType] ?: emptyList()
    val formData = remember { mutableStateMapOf<String, String>() }
    val scrollState = rememberScrollState()
    Scaffold(
        topBar = {
            ScannerTopBar(
                title = qrType.title,
                onBackClick = onBackClick
            )
        },
        containerColor = BackgroundDark
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .verticalScroll(scrollState)
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            ScannerIconCard(icon = getIconForType(
                qrType
            )
            )
            Spacer(modifier = Modifier.height(32.dp))
            fields.forEach { field ->
                ScannerTextField(
                    value = formData[field.key] ?: "",
                    onValueChange = { formData[field.key] = it },
                    label = field.label,
                    hint = field.hint,
                    isMultiLine = field.isMultiLine
                )
                Spacer(modifier = Modifier.height(16.dp))
            }
            Spacer(modifier = Modifier.weight(1f))
            ScannerButton(
                text = "Generate QR Code",
                onClick = { onGenerateClick(formData) }
            )
        }
    }
}
private fun getIconForType(type: QrType): ImageVector = when (type) {
    QrType.TEXT -> Icons.Default.TextFields
    QrType.WEBSITE -> Icons.Default.Language
    QrType.WIFI -> Icons.Default.Wifi
    QrType.EVENT -> Icons.Default.Event
    QrType.CONTACT -> Icons.Default.Person
    QrType.BUSINESS -> Icons.Default.Business
    QrType.WHATSAPP -> Icons.AutoMirrored.Filled.Chat
    QrType.TWITTER -> Icons.Default.Share
    QrType.EMAIL -> Icons.Default.Email
    QrType.INSTAGRAM -> Icons.Default.CameraAlt
    QrType.PHONE -> Icons.Default.Phone
}
