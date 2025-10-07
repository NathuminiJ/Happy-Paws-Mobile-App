package com.example.happypawspets.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.happypawspets.ui.components.BottomNavigationBar
import com.example.happypawspets.ui.viewmodel.AuthViewModel

@Composable
fun MainScreen(
    onProductClick: (Int) -> Unit = {},
    onCheckoutClick: () -> Unit = {},
    onSignOut: () -> Unit = {},
    authViewModel: AuthViewModel = viewModel()
) {
    var currentRoute by remember { mutableStateOf("home") }

    Scaffold(
        bottomBar = {
            BottomNavigationBar(
                currentRoute = currentRoute,
                onNavigate = { route ->
                    currentRoute = route
                }
            )
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            when (currentRoute) {
                "home" -> HomeScreen(onProductClick = onProductClick)
                "shop" -> ShopScreen(onProductClick = onProductClick)
                "cart" -> CartScreen(onCheckoutClick = onCheckoutClick)
                "profile" -> ProfileScreen(
                    onSignOut = onSignOut,
                    authViewModel = authViewModel
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun MainScreenPreview() {
    MainScreen()
}
