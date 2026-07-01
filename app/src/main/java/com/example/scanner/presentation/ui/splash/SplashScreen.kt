package com.example.scanner.presentation.ui.splash
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.scanner.R
import com.example.scanner.presentation.base.BaseScreen
import com.example.scanner.presentation.base.BaseViewModel
import com.example.scanner.presentation.navigation.NavigationAction
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharedFlow

@Composable
fun SplashScreen(
    baseUIEvents: SharedFlow<BaseViewModel.BaseViewModelEvents> = MutableSharedFlow(),
    state: SplashState = SplashState(),
    navigation: (NavigationAction) -> Unit = {},
    actionEvent: (SplashIntent) -> Unit = {}
) {

    BaseScreen(
        baseUIEvents = baseUIEvents,
        navigation  = navigation,
    ) {

        LaunchedEffect(Unit) {
            actionEvent.invoke(SplashIntent.StartSplash)
        }
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFF1E1E22)),
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter = painterResource(R.drawable.logo),
                contentDescription = "Logo",
                modifier = Modifier.size(140.dp)
            )
        }
    }
}