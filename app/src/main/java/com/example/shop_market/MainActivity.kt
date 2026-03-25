package com.example.shop_market

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.rememberNavController
import com.example.shop_market.data.preferences.UserPrefs
import com.example.shop_market.data.repository.CategoryRepository
import com.example.shop_market.data.repository.ProductRepository
import com.example.shop_market.data.repository.UserRepository
import com.example.shop_market.ui.navigation.AppNavGraph
import com.example.shop_market.ui.navigation.Screen
import com.example.shop_market.ui.theme.Shop_marketTheme
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    @Inject
    lateinit var userRepository: UserRepository

    @Inject
    lateinit var userPrefs: UserPrefs

    @Inject
    lateinit var categoryRepository: CategoryRepository

    @Inject
    lateinit var productRepository: ProductRepository

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Shop_marketTheme {
                val navController = rememberNavController()
                val startDestination = if (userPrefs.isLoggedIn()) {
                    Screen.Home.route
                } else {
                    Screen.Login.route
                }
                AppNavGraph(
                    navController = navController,
                    startDestination = startDestination,
                    userRepository = userRepository,
                    userPrefs = userPrefs,
                    categoryRepository = categoryRepository,
                    productRepository = productRepository
                )
            }
        }
    }
}