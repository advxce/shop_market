package com.example.shop_market.ui.screens


import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.shop_market.data.preferences.UserPrefs
import com.example.shop_market.data.repository.UserRepository
import com.example.shop_market.ui.viewmodels.AuthViewModel

class AuthViewModelFactory(
    private val userRepository: UserRepository,
    private val userPrefs: UserPrefs
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(AuthViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return AuthViewModel(userRepository, userPrefs) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}