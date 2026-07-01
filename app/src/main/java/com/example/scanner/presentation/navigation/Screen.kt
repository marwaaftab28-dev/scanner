package com.example.scanner.presentation.navigation
sealed class Screen(val route: String) {
    data object Splash : Screen("splash")
    data object Onboarding : Screen("onboarding")
    data object Main : Screen("main")

    data object Generate : Screen("generate")
    data object Scan : Screen("scan")
    data object History : Screen("history")
    object Settings     : Screen("settings")
    data object esult : Screen("result/{content}") {
        fun createRoute(content: String) = "result/${java.net.URLEncoder.encode(content, "UTF-8")}"
    }
    data object Result : Screen("result/{content}") {
        fun createRoute(content: String) = "result/${java.net.URLEncoder.encode(content, "UTF-8")}"
    }
    data object GenerateForm : Screen("generate_form/{qrType}") {
        fun createRoute(qrType: String) = "generate_form/$qrType"
    }
}
