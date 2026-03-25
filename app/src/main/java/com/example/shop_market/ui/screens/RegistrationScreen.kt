package com.example.shop_market.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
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
import com.example.shop_market.ui.viewmodels.AuthViewModel
import com.example.shop_market.ui.viewmodels.RegisterState
import android.widget.Toast
import androidx.compose.runtime.collectAsState

@Composable
fun RegistrationScreen(
    nav: NavHostController,
    userRepository: UserRepository,
    userPrefs: UserPrefs
) {
    val vm: AuthViewModel = viewModel(
        factory = AuthViewModelFactory(userRepository, userPrefs)
    )

    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var isAdmin by remember { mutableStateOf(false) }
    val context = LocalContext.current
    val registerState by vm.registerState.collectAsState()

    // Обработка результата регистрации
    LaunchedEffect(registerState) {
        when (registerState) {
            is RegisterState.Success -> {
                Toast.makeText(context, "Регистрация успешна! Войдите в систему", Toast.LENGTH_LONG).show()
                nav.popBackStack()
                vm.clearStates()
            }
            is RegisterState.Error -> {
                Toast.makeText(
                    context,
                    (registerState as RegisterState.Error).message,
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
        Text("Регистрация", fontSize = 22.sp)
        Spacer(Modifier.height(16.dp))

        OutlinedTextField(
            value = username,
            onValueChange = { username = it },
            label = { Text("Логин") },
            enabled = registerState !is RegisterState.Loading
        )

        Spacer(Modifier.height(8.dp))

        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = { Text("Пароль") },
            enabled = registerState !is RegisterState.Loading
        )

        Row(verticalAlignment = Alignment.CenterVertically) {
            Checkbox(
                checked = isAdmin,
                onCheckedChange = { isAdmin = it },
                enabled = registerState !is RegisterState.Loading
            )
            Text("Администратор")
        }

        Spacer(Modifier.height(12.dp))

        Button(
            onClick = {
                vm.register(username, password, if (isAdmin) "ADMIN" else "USER")
            },
            enabled = registerState !is RegisterState.Loading &&
                    username.isNotBlank() &&
                    password.length >= 6
        ) {
            if (registerState is RegisterState.Loading) {
                CircularProgressIndicator(modifier = Modifier.size(20.dp))
            } else {
                Text("Создать аккаунт")
            }
        }
    }
}