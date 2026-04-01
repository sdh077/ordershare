package com.sdh.ordershare.navigation

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

@Composable
fun OrderNavGraph() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Routes.LOGIN
    ) {
        composable(Routes.LOGIN) {
            Text("Login Screen")
        }
        composable(Routes.HOME) {
            Text("Home Screen")
        }
        composable(Routes.INVENTORY) {
            Text("Inventory Screen")
        }
        composable(Routes.SNAPSHOT) {
            Text("Snapshot Screen")
        }
    }
}