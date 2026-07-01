package com.example.scanner.presentation.generate
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.scanner.R
import com.example.scanner.presentation.ui.dashboard.generate.home.GenerateEffect
import com.example.scanner.presentation.ui.dashboard.generate.home.GenerateIntent
import com.example.scanner.presentation.ui.dashboard.generate.home.GenerateState
import com.example.scanner.presentation.ui.dashboard.generate.home.GenerateViewModel
import com.example.scanner.theme.BackgroundDark
import com.example.scanner.theme.CardBackground
import com.example.scanner.theme.PrimaryOrange
data class QrType(
    val label: String,
    val icon: Int
)
fun getQrTypes(): List<QrType> = listOf(
    QrType("Text", R.drawable.yellow),
    QrType("Website", R.drawable.website),
    QrType("Wi-Fi", R.drawable.wifi),
    QrType("Event", R.drawable.event),
    QrType("Contact", R.drawable.contact),
    QrType("Business", R.drawable.business),
    QrType("Location", R.drawable.location),
    QrType("WhatsApp", R.drawable.whatsapp),
    QrType("Email", R.drawable.mail),
    QrType("Twitter", R.drawable.twitter),
    QrType("Instagram", R.drawable.instagram),
    QrType("Telephone", R.drawable.telephone),
)
@Composable
fun GenerateScreen(
    onItemClick: (String) -> Unit = {},
    onSettingsClick: () -> Unit = {},
    viewModel: GenerateViewModel = viewModel()
) {
    val state by viewModel.state.collectAsState()
    LaunchedEffect(Unit) {
        viewModel.effect.collect { effect ->
            when (effect) {
                is GenerateEffect.NavigateToForm     -> onItemClick(effect.label)
                is GenerateEffect.NavigateToSettings -> onSettingsClick()
            }
        }
    }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundDark)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp, vertical = 24.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text       = "Generate QR",
                color      = Color.White,
                fontSize   = 24.sp,
                fontWeight = FontWeight.Bold
            )
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(CardBackground)
                    .clickable { viewModel.onIntent(GenerateIntent.OnSettingsClick) },
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Menu,
                    contentDescription = "Settings",
                    tint = PrimaryOrange,
                    modifier = Modifier.size(24.dp)
                )
            }
        }
        LazyVerticalGrid(
            columns               = GridCells.Fixed(3),
            modifier              = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp),
            verticalArrangement   = Arrangement.spacedBy(16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            contentPadding        = PaddingValues(bottom = 100.dp)
        ) {
            items(state.qrTypes) { qrType ->
                QrTypeCard(
                    qrType  = qrType,
                    onClick = {
                        viewModel.onIntent(GenerateIntent.OnItemClick(qrType.label))
                    }
                )
            }
        }
    }
}
@Composable
fun QrTypeCard(
    qrType: QrType,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .aspectRatio(1f)
            .clip(RoundedCornerShape(16.dp))
            .background(CardBackground)
            .clickable { onClick() },
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Icon(
                painter            = painterResource(id = qrType.icon),
                contentDescription = qrType.label,
                tint               = PrimaryOrange,
                modifier           = Modifier.size(36.dp)
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text       = qrType.label,
                color      = PrimaryOrange,
                fontSize   = 12.sp,
                fontWeight = FontWeight.Medium
            )
        }
    }
}
