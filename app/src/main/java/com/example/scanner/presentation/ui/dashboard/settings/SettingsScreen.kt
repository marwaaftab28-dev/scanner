package com.example.scanner.presentation.ui.dashboard.settings

import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import org.koin.androidx.compose.koinViewModel
private val BgDark       = Color(0xFF3A3A3A)
private val CardDark     = Color(0xFF4A4A4A)
private val YellowAccent = Color(0xFFFFA500)
private val TextWhite    = Color(0xFFFFFFFF)
private val TextGray     = Color(0xFFAAAAAA)
@Composable
fun SettingsScreen(
    navController: NavController,
    viewModel: SettingsViewModel = koinViewModel()
)
 {
     val state by viewModel.state.collectAsState()
     val context = LocalContext.current
     LaunchedEffect(Unit) {
         viewModel.effect.collect { effect ->
             when (effect) {
                 is SettingsEffect.OpenUrl -> {
                     val url =
                         if (effect.url == "PLAY_STORE") {
                             "https://play.google.com/store/apps/details?id=${context.packageName}"
                         } else {
                             effect.url
                         }
                     openUrl(context, url)
                 }
                 SettingsEffect.ShareApplication -> {
                     shareApp(context)
                 }
             }
         }
     }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BgDark)
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 24.dp)
        ) {
            Icon(
                imageVector        = Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = "Back",
                tint               = YellowAccent,
                modifier           = Modifier
                    .size(28.dp)
                    .clickable { navController.popBackStack() }
            )
        }
        SectionTitle("Settings")
        Spacer(Modifier.height(12.dp))
        SettingsCard {
            SettingsToggleRow(
                icon            = Icons.Default.Vibration,
                title           = "Vibrate",
                subtitle        = "Vibration when scan is done.",
                checked         = state.vibrateEnabled,
                onCheckedChange = { viewModel.onIntent(SettingsIntent.ToggleVibrate(it)) }
            )
            HorizontalDivider(color = BgDark, thickness = 1.dp)
            SettingsToggleRow(
                icon            = Icons.Default.NotificationsActive,
                title           = "Beep",
                subtitle        = "Beep when scan is done.",
                checked         = state.beepEnabled,
                onCheckedChange = { viewModel.onIntent(SettingsIntent.ToggleBeep(it)) }
            )
        }
        Spacer(Modifier.height(28.dp))
        SectionTitle("Support")
        Spacer(Modifier.height(12.dp))
        SettingsCard {
            SupportRow(
                icon     = Icons.Default.Star,
                title    = "Rate Us",
                subtitle = "Your best reward to us.",
                onClick  = {
                    viewModel.onIntent(SettingsIntent.RateUs)
                }
            )
            HorizontalDivider(color = BgDark, thickness = 1.dp)
            SupportRow(
                icon     = Icons.Default.Share,
                title    = "Share",
                subtitle = "Share app with others.",
                onClick  = { viewModel.onIntent(SettingsIntent.ShareApp) }
            )
            HorizontalDivider(color = BgDark, thickness = 1.dp)
            SupportRow(
                icon     = Icons.Default.Security,
                title    = "Privacy Policy",
                subtitle = "Follow our policies that benefits you.",
                onClick  = { viewModel.onIntent(SettingsIntent.PrivacyPolicy) }
            )
        }
        Spacer(Modifier.height(24.dp))
    }
}
@Composable
private fun SectionTitle(title: String) {
    Text(text = title, color = YellowAccent, fontSize = 18.sp, fontWeight = FontWeight.Bold)
}
@Composable
private fun SettingsCard(content: @Composable ColumnScope.() -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(CardDark),
        content = content
    )
}
@Composable
private fun SettingsToggleRow(
    icon: ImageVector,
    title: String,
    subtitle: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(imageVector = icon, contentDescription = title, tint = YellowAccent, modifier = Modifier.size(22.dp))
        Spacer(Modifier.width(12.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(text = title,    color = TextWhite, fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
            Text(text = subtitle, color = TextGray,  fontSize = 12.sp)
        }
        Switch(
            checked         = checked,
            onCheckedChange = onCheckedChange,
            colors          = SwitchDefaults.colors(
                checkedThumbColor   = Color.White,
                checkedTrackColor   = YellowAccent,
                uncheckedThumbColor = Color.White,
                uncheckedTrackColor = Color(0xFF6B6B6B)
            )
        )
    }
}
@Composable
private fun SupportRow(
    icon: ImageVector,
    title: String,
    subtitle: String,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(imageVector = icon, contentDescription = title, tint = YellowAccent, modifier = Modifier.size(22.dp))
        Spacer(Modifier.width(12.dp))
        Column {
            Text(text = title,    color = TextWhite, fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
            Text(text = subtitle, color = TextGray,  fontSize = 12.sp)
        }
    }
}
private fun openUrl(context: Context, url: String) {
    context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
}
private fun shareApp(context: Context) {
    val intent = Intent(Intent.ACTION_SEND).apply {
        type = "text/plain"
        putExtra(Intent.EXTRA_TEXT,
            "Check out this app: https://play.google.com/store/apps/details?id=${context.packageName}")
    }
    context.startActivity(Intent.createChooser(intent, "Share via"))
}
