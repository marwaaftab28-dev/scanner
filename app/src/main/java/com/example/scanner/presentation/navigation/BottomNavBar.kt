package com.example.scanner.presentation.navigation
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.QrCode
import androidx.compose.material.icons.filled.QrCodeScanner
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.scanner.theme.CardBackground
import com.example.scanner.theme.PrimaryOrange
@Composable
fun BottomNavBar(
    currentRoute: String?,
    onNavigate: (String) -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(90.dp)
            .background(Color.Transparent),
        contentAlignment = Alignment.BottomCenter
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(65.dp)
                .background(CardBackground, RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp))
                .padding(horizontal = 32.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            NavBarItem(
                icon = Icons.Default.QrCode,
                label = "Generate",
                isSelected = currentRoute == Screen.Generate.route,
                onClick = { onNavigate(Screen.Generate.route) }
            )
            Spacer(modifier = Modifier.width(64.dp))
            NavBarItem(
                icon = Icons.Default.History,
                label = "History",
                isSelected = currentRoute == Screen.History.route,
                onClick = { onNavigate(Screen.History.route) }
            )
        }
        Box(
            modifier = Modifier
                .offset(y = (-25).dp)
                .size(70.dp)
                .clip(CircleShape)
                .background(PrimaryOrange)
                .clickable { onNavigate(Screen.Scan.route) },
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Default.QrCodeScanner,
                contentDescription = "Scan",
                tint = Color.Black,
                modifier = Modifier.size(32.dp)
            )
        }
    }
}
@Composable
fun NavBarItem(
    icon: ImageVector,
    label: String,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Column(
        modifier = Modifier.clickable { onClick() },
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Icon(
            imageVector = icon,
            contentDescription = label,
            tint = if (isSelected) PrimaryOrange else Color.White.copy(alpha = 0.6f),
            modifier = Modifier.size(24.dp)
        )
        Text(
            text = label,
            color = if (isSelected) PrimaryOrange else Color.White.copy(alpha = 0.6f),
            fontSize = 10.sp
        )
    }
}
