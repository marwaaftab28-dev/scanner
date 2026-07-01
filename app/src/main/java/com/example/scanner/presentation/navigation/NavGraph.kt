package com.example.scanner.presentation.navigation
import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.scanner.data.local.HistoryEntity
import com.example.scanner.domain.model.QrType
import com.example.scanner.domain.repository.HistoryRepository
import com.example.scanner.presentation.generate.GenerateScreen
import com.example.scanner.presentation.ui.dashboard.generate.form.DynamicQrFormScreen
import com.example.scanner.presentation.ui.dashboard.history.HistoryScreen
import com.example.scanner.presentation.ui.dashboard.history.HistoryViewModel
import com.example.scanner.presentation.ui.dashboard.scan.ScanScreen
import com.example.scanner.presentation.ui.dashboard.settings.SettingsScreen
import com.example.scanner.presentation.ui.onboarding.LetsStartScreen
import com.example.scanner.presentation.ui.result.QrResultScreen
import com.example.scanner.presentation.ui.splash.SplashScreen
import com.example.scanner.presentation.ui.splash.SplashViewModel
import kotlinx.coroutines.launch
import org.koin.androidx.compose.get
import org.koin.androidx.compose.koinViewModel
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
@Composable
fun SetUpNavGraph(
    navController: NavHostController = rememberNavController()
) {
    val historyRepository: HistoryRepository = get()
    val scope = rememberCoroutineScope()
    NavHost(
        navController = navController,
        startDestination = Screen.Splash.route,
        enterTransition = { slideIntoContainer(AnimatedContentTransitionScope.SlideDirection.Left, tween(700)) },
        exitTransition = { slideOutOfContainer(AnimatedContentTransitionScope.SlideDirection.Left, tween(700)) },
        popEnterTransition = { slideIntoContainer(AnimatedContentTransitionScope.SlideDirection.Right, tween(700)) },
        popExitTransition = { slideOutOfContainer(AnimatedContentTransitionScope.SlideDirection.Right, tween(700)) }
    ) {
        composable(Screen.Splash.route) {
            val viewModel: SplashViewModel = koinViewModel()
            SplashScreen(
                baseUIEvents = viewModel.baseUIEvents,
                navigation = { handleNavigation(it, navController) },
                state = viewModel.state,
                actionEvent = viewModel::onIntent
            )
        }
        composable(Screen.Onboarding.route) {
            LetsStartScreen(onStartClick = {
                navController.navigate(Screen.Main.route) {
                    popUpTo(Screen.Onboarding.route) { inclusive = true }
                }
            })
        }
        composable(Screen.Main.route) {
            MainScreen(navController = navController, historyRepository = historyRepository)
        }
        composable(Screen.GenerateForm.route) { backStackEntry ->
            val typeStr = backStackEntry.arguments?.getString("qrType") ?: QrType.TEXT.name
            val qrType = try {
                QrType.valueOf(typeStr)
            } catch (e: Exception) {
                QrType.TEXT
            }
            DynamicQrFormScreen(
                qrType = qrType,
                onBackClick = { navController.popBackStack() },
                onGenerateClick = { data ->
                    val content = data.values.joinToString("\n")
                    scope.launch {
                        historyRepository.insert(
                            HistoryEntity(
                                title = qrType.title,
                                content = content,
                                date = SimpleDateFormat(
                                    "dd MMM yyyy, hh:mm a",
                                    Locale.getDefault()
                                ).format(Date()),
                                type = "Create"
                            )
                        )
                    }
                    navController.navigate(Screen.Result.createRoute(content))
                }
            )
        }
        composable(Screen.Settings.route) {
            SettingsScreen(navController = navController)
        }
        composable(Screen.Result.route) { backStackEntry ->
            val content = backStackEntry.arguments?.getString("content") ?: ""
            QrResultScreen(
                content = java.net.URLDecoder.decode(content, "UTF-8"),
                onBackClick = { navController.popBackStack() }
            )
        }
    }
}
@Composable
fun MainScreen(navController: NavHostController, historyRepository: HistoryRepository) {
    val innerNavController = rememberNavController()
    val navBackStackEntry by innerNavController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route
    val scope = rememberCoroutineScope()
    Scaffold(
        containerColor = Color(0xFF1E1E22),
        bottomBar = {
            BottomNavBar(
                currentRoute = currentRoute,
                onNavigate = { route ->
                    innerNavController.navigate(route) {
                        popUpTo(innerNavController.graph.startDestinationId) { saveState = true }
                        launchSingleTop = true
                        restoreState = true
                    }
                }
            )
        }
    ) { padding ->
        NavHost(
            navController = innerNavController,
            startDestination = Screen.Generate.route,
            modifier = Modifier.padding(padding)
        ) {
            composable(Screen.Generate.route) {
                GenerateScreen(
                    onItemClick = { label ->
                        val qrType = when(label) {
                            "Text" -> QrType.TEXT
                            "Website" -> QrType.WEBSITE
                            "Wi-Fi" -> QrType.WIFI
                            "Event" -> QrType.EVENT
                            "Contact" -> QrType.CONTACT
                            "Business" -> QrType.BUSINESS
                            "WhatsApp" -> QrType.WHATSAPP
                            "Email" -> QrType.EMAIL
                            "Twitter" -> QrType.TWITTER
                            "Instagram" -> QrType.INSTAGRAM
                            "Telephone" -> QrType.PHONE
                            else -> QrType.TEXT
                        }
                        navController.navigate(Screen.GenerateForm.createRoute(qrType.name))
                    },
                    onSettingsClick = {
                        navController.navigate(Screen.Settings.route)
                    }
                )
            }
            composable(Screen.Scan.route) {
                ScanScreen(
                    onQrScanned = { content ->
                        scope.launch {
                            historyRepository.insert(
                                HistoryEntity(
                                    title = content.take(30),
                                    content = content,
                                    date = SimpleDateFormat("dd MMM yyyy, hh:mm a", Locale.getDefault()).format(Date()),
                                    type = "Scan"
                                )
                            )
                        }
                        navController.navigate(Screen.Result.createRoute(content))
                    }
                )
            }
            composable(Screen.History.route) {
                val viewModel: HistoryViewModel = koinViewModel()
                HistoryScreen(
                    viewModel = viewModel,
                    onItemClick = { item ->
                        navController.navigate(Screen.Result.createRoute(item.content))
                    }
                )
            }
        }
    }
}
