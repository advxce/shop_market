package com.example.shop_market.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.example.shop_market.data.repository.UserRepository
import com.example.shop_market.data.preferences.UserPrefs
import com.example.shop_market.ui.navigation.Screen
import com.example.shop_market.ui.viewmodels.AuthViewModel
import com.example.shop_market.ui.viewmodels.LoginState
import android.widget.Toast
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun LoginScreen(
    nav: NavHostController,
    userRepository: UserRepository,
    userPrefs: UserPrefs
) {
    // Создаем ViewModel через фабрику
    val vm: AuthViewModel = viewModel(
        factory = AuthViewModelFactory(userRepository, userPrefs)
    )

    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    val context = LocalContext.current
    val loginState by vm.loginState.collectAsState()

    // Обработка результата входа
    LaunchedEffect(loginState) {
        when (loginState) {
            is LoginState.Success -> {
                Toast.makeText(context, "Вход выполнен успешно!", Toast.LENGTH_SHORT).show()
                nav.navigate(Screen.Home.route) {
                    popUpTo(Screen.Login.route) { inclusive = true }
                }
                vm.clearStates()
            }
            is LoginState.Error -> {
                Toast.makeText(
                    context,
                    (loginState as LoginState.Error).message,
                    Toast.LENGTH_SHORT
                ).show()
                vm.clearStates()
            }
            else -> {}
        }
    }

    Column(
        Modifier.fillMaxSize().padding(40.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Вход", fontSize = 22.sp)
        Spacer(Modifier.height(16.dp))

        OutlinedTextField(
            value = username,
            onValueChange = { username = it },
            label = { Text("Логин") },
            enabled = loginState !is LoginState.Loading
        )

        Spacer(Modifier.height(8.dp))

        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = { Text("Пароль") },
            enabled = loginState !is LoginState.Loading
        )

        Spacer(Modifier.height(12.dp))

        Button(
            onClick = { vm.login(username, password) },
            enabled = loginState !is LoginState.Loading &&
                    username.isNotBlank() &&
                    password.isNotBlank()
        ) {
            if (loginState is LoginState.Loading) {
                CircularProgressIndicator(modifier = Modifier.size(20.dp))
            } else {
                Text("Войти")
            }
        }

        TextButton(
            onClick = { nav.navigate("register") },
            enabled = loginState !is LoginState.Loading
        ) {
            Text("Регистрация")
        }
    }
}