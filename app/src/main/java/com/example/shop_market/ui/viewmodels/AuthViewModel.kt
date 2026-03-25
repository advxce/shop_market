package com.example.shop_market.ui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.shop_market.data.entities.User
import com.example.shop_market.data.preferences.UserPrefs
import com.example.shop_market.data.repository.UserRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AuthViewModel @Inject constructor(
    private val repo: UserRepository,
    private val prefs: UserPrefs
) : ViewModel() {

    private val _loginState = MutableStateFlow<LoginState>(LoginState.Idle)
    val loginState: StateFlow<LoginState> = _loginState

    private val _registerState = MutableStateFlow<RegisterState>(RegisterState.Idle)
    val registerState: StateFlow<RegisterState> = _registerState

    fun login(username: String, password: String) {
        viewModelScope.launch {
            _loginState.value = LoginState.Loading
            val user = repo.login(username, password)
            if (user != null) {
                prefs.saveUser(user.username, user.role)
                _loginState.value = LoginState.Success(user)
            } else {
                _loginState.value = LoginState.Error("Неверные данные")
            }
        }
    }

    fun register(username: String, password: String, role: String) {
        viewModelScope.launch {
            _registerState.value = RegisterState.Loading
            repo.register(User(username = username, password = password, role = role))
            _registerState.value = RegisterState.Success
        }
    }

    fun getPrefs(): UserPrefs = prefs

    fun logout() {
        prefs.logout()
    }

    fun clearStates() {
        _loginState.value = LoginState.Idle
        _registerState.value = RegisterState.Idle
    }
}

sealed class LoginState {
    object Idle : LoginState()
    object Loading : LoginState()
    data class Success(val user: User) : LoginState()
    data class Error(val message: String) : LoginState()
}

sealed class RegisterState {
    object Idle : RegisterState()
    object Loading : RegisterState()
    object Success : RegisterState()
    data class Error(val message: String) : RegisterState()
}