package com.example.budakattu_sante

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.budakattu_sante.ui.screens.*
import com.example.budakattu_sante.ui.theme.Budakattu_SanteTheme
import com.example.budakattu_sante.ui.viewmodel.SanteViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Budakattu_SanteTheme {
                val navController = rememberNavController()
                val viewModel: SanteViewModel = viewModel()
                val products by viewModel.allProducts.collectAsState(initial = emptyList())

                NavHost(navController = navController, startDestination = "login") {
                    composable("login") {
                        LoginScreen { isAdmin ->
                            viewModel.setAdmin(isAdmin)
                            navController.navigate("catalog")
                        }
                    }
                    composable("catalog") {
                        ProductCatalogScreen(
                            viewModel = viewModel,
                            onProductClick = { product ->
                                navController.navigate("detail/${product.id}")
                            },
                            onAddProductClick = { navController.navigate("add_product") },
                            onViewLogsClick = { navController.navigate("logs") }
                        )
                    }
                    composable("add_product") {
                        AddProductScreen(
                            viewModel = viewModel,
                            onBack = { navController.popBackStack() }
                        )
                    }
                    composable("detail/{productId}") { backStackEntry ->
                        val productId = backStackEntry.arguments?.getString("productId")?.toIntOrNull()
                        val product = products.find { it.id == productId }
                        if (product != null) {
                            ProductDetailScreen(
                                product = product,
                                viewModel = viewModel,
                                onBack = { navController.popBackStack() }
                            )
                        }
                    }
                    composable("logs") {
                        SupplyLogScreen(
                            viewModel = viewModel,
                            onBack = { navController.popBackStack() }
                        )
                    }
                }
            }
        }
    }
}
