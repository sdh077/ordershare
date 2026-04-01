package com.sdh.ordershare

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.sdh.ordershare.navigation.Routes
import com.sdh.ordershare.ui.home.HomeRoute
import com.sdh.ordershare.ui.inventory.InventoryScreen
import com.sdh.ordershare.ui.login.LoginScreen
import com.sdh.ordershare.ui.snapshot.SnapshotScreen
import com.sdh.ordershare.ui.theme.OrdershareTheme
import com.sdh.ordershare.util.AppConfig

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            OrdershareTheme {
                OrdershareApp()
            }
        }
    }
}

@Composable
fun OrdershareApp() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Routes.LOGIN
    ) {
        composable(Routes.LOGIN) {
            LoginScreen(
                onLoginSuccess = {
                    navController.navigate(Routes.HOME) {
                        popUpTo(Routes.LOGIN) { inclusive = true }
                        launchSingleTop = true
                    }
                }
            )
        }

        composable(Routes.HOME) {
            HomeRoute(
                onGoInventory = {
                    navController.navigate("${Routes.INVENTORY}/${AppConfig.TEST_STORE_ID}")
                },
                onGoSnapshot = {
                    navController.navigate("${Routes.SNAPSHOT}/${AppConfig.TEST_STORE_ID}")
                },
                onLogoutSuccess = {
                    navController.navigate(Routes.LOGIN) {
                        popUpTo(0) { inclusive = true }
                        launchSingleTop = true
                    }
                }
            )
        }

        composable(
            route = "${Routes.INVENTORY}/{storeId}",
            arguments = listOf(
                navArgument("storeId") {
                    type = NavType.StringType
                }
            )
        ) { backStackEntry ->
            val storeId = backStackEntry.arguments?.getString("storeId").orEmpty()

            InventoryScreen(
                storeId = storeId,
                onGoSnapshot = { nextStoreId ->
                    navController.navigate("${Routes.SNAPSHOT}/$nextStoreId")
                }
            )
        }

        composable(
            route = "${Routes.SNAPSHOT}/{storeId}",
            arguments = listOf(
                navArgument("storeId") {
                    type = NavType.StringType
                }
            )
        ) { backStackEntry ->
            val storeId = backStackEntry.arguments?.getString("storeId").orEmpty()

            SnapshotScreen(
                storeId = storeId
            )
        }
    }
}