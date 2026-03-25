package com.example.shop_market.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.shop_market.data.preferences.UserPrefs
import com.example.shop_market.data.repository.CategoryRepository
import com.example.shop_market.data.repository.ProductRepository
import com.example.shop_market.data.repository.UserRepository
import com.example.shop_market.ui.screens.*

@Composable
fun AppNavGraph(
    navController: NavHostController,
    startDestination: String,
    userRepository: UserRepository,
    userPrefs: UserPrefs,
    categoryRepository: CategoryRepository,
    productRepository: ProductRepository
) {
    NavHost(navController, startDestination = startDestination) {
        composable(Screen.Login.route) {
            LoginScreen(navController, userRepository, userPrefs)
        }
        composable(Screen.Register.route) {
            RegistrationScreen(navController, userRepository, userPrefs)
        }
        composable(Screen.Home.route) {
            HomeScreen(navController, userRepository, userPrefs)
        }
        composable(Screen.Categories.route) {
            CategoryScreen(navController, categoryRepository)
        }
        composable(Screen.Products.route) {
            ProductsScreen(navController, productRepository, categoryRepository)
        }
    }
}