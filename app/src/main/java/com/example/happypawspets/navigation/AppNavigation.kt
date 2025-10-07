package com.example.happypawspets.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import androidx.navigation.NavType
import com.example.happypawspets.ui.screens.LoginScreen
import com.example.happypawspets.ui.screens.MainScreen
import com.example.happypawspets.ui.screens.ProductDetailScreen
import com.example.happypawspets.ui.screens.SplashScreen
import com.example.happypawspets.ui.screens.CheckoutFormScreen
import com.example.happypawspets.ui.viewmodel.AuthViewModel

@Composable
fun AppNavigation(navController: NavHostController) {
    val authViewModel: AuthViewModel = viewModel()
    val uiState by authViewModel.uiState.collectAsState()

    // Navigate based on authentication state
    LaunchedEffect(uiState.isAuthenticated) {
        if (!uiState.isAuthenticated && navController.currentDestination?.route == "main") {
            navController.navigate("login") {
                popUpTo(0) { inclusive = true }
            }
        }
    }

    NavHost(
        navController = navController,
        startDestination = "splash"
    ) {
        composable("splash") {
            SplashScreen(
                onNavigateToLogin = {
                    if (uiState.isAuthenticated) {
                        navController.navigate("main") {
                            popUpTo("splash") { inclusive = true }
                        }
                    } else {
                        navController.navigate("login") {
                            popUpTo("splash") { inclusive = true }
                        }
                    }
                }
            )
        }

        composable("login") {
            LoginScreen(
                onLoginSuccess = {
                    navController.navigate("main") {
                        popUpTo("login") { inclusive = true }
                    }
                },
                authViewModel = authViewModel
            )
        }

        composable("main") {
            MainScreen(
                onProductClick = { productId ->
                    navController.navigate("product_detail/$productId")
                },
                onCheckoutClick = {
                    navController.navigate("checkout")
                },
                onSignOut = {
                    navController.navigate("login") {
                        popUpTo(0) { inclusive = true }
                    }
                },
                authViewModel = authViewModel
            )
        }

        composable("checkout") {
            CheckoutFormScreen(
                onBackClick = {
                    navController.popBackStack()
                },
                onOrderPlaced = {
                    navController.navigate("main") {
                        popUpTo("main") { inclusive = false }
                    }
                }
            )
        }

        composable(
            route = "product_detail/{productId}",
            arguments = listOf(navArgument("productId") { type = NavType.IntType })
        ) { backStackEntry ->
            val productId = backStackEntry.arguments?.getInt("productId") ?: 1
            ProductDetailScreen(
                productId = productId,
                onBackClick = {
                    navController.popBackStack()
                },
                onCartClick = {
                    // TODO: Navigate to cart screen
                }
            )
        }
    }
}
