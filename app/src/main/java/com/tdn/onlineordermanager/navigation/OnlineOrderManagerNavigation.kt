package com.tdn.onlineordermanager.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.tdn.onlineordermanager.ui.screens.CancelOrdersScreen
import com.tdn.onlineordermanager.ui.screens.MainScreen
import com.tdn.onlineordermanager.viewmodel.OrderViewModel

sealed class Screen(val route: String) {
    object Main : Screen("main")
    object CancelledOrders : Screen("cancelled_orders")
}

@Composable
fun OrderConfirmationNavigation(
    navController: NavHostController = rememberNavController(),
    orderViewModel: OrderViewModel
) {
    NavHost (
        navController = navController,
        startDestination = Screen.Main.route
    ) {
        composable (Screen.Main.route) {
            MainScreen (
                orderViewModel = orderViewModel,
                onNavigateToCancelled = {
                    navController.navigate(Screen.CancelledOrders.route)
                }
            )
        }

        composable(Screen.CancelledOrders.route) {
            CancelOrdersScreen(
                orderViewModel = orderViewModel,
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}