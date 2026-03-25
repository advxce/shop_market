package com.example.shop_market.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.example.shop_market.data.repository.UserRepository
import com.example.shop_market.data.preferences.UserPrefs
import com.example.shop_market.ui.navigation.Screen
import com.example.shop_market.ui.viewmodels.AuthViewModel

@Composable
fun HomeScreen(
    nav: NavHostController,
    userRepository: UserRepository,
    userPrefs: UserPrefs
) {
    val vm: AuthViewModel = viewModel(
        factory = AuthViewModelFactory(userRepository, userPrefs)
    )

    val userRole = vm.getPrefs().getUserRole() ?: "USER"

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // Приветствие
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.primaryContainer
            )
        ) {
            Column(
                modifier = Modifier.padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Добро пожаловать!",
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = userRole,
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        // Кнопки меню
        if (userRole == "ADMIN") {
            // Кнопка для администратора
            MenuButton(
                text = "Управление категориями",
                onClick = { nav.navigate(Screen.Categories.route) }
            )

            Spacer(modifier = Modifier.height(16.dp))

            MenuButton(
                text = "Управление товарами",
                onClick = { nav.navigate(Screen.Products.route) }
            )
        } else {
            // Кнопка для обычного пользователя
            MenuButton(
                text = "Просмотр товаров",
                onClick = { nav.navigate(Screen.Products.route) }
            )
        }

        Spacer(modifier = Modifier.height(32.dp))

        // Кнопка выхода
        OutlinedButton(
            onClick = {
                vm.logout()
                nav.navigate(Screen.Login.route) {
                    popUpTo(0) { inclusive = true }
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Выйти")
        }
    }
}

@Composable
fun MenuButton(
    text: String,
    onClick: () -> Unit
) {
    Button(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .height(56.dp)
    ) {
        Text(text, style = MaterialTheme.typography.titleMedium)
    }
}