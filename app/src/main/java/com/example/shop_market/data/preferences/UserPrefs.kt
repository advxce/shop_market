package com.example.shop_market.data.preferences

import android.content.Context
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject

class UserPrefs @Inject constructor(@ApplicationContext context: Context) {
    private val prefs = context.getSharedPreferences("user_prefs", Context.MODE_PRIVATE)

    fun saveUser(username: String, role: String) {
        prefs.edit().putString("username", username).putString("role", role).apply()
    }

    fun getUserRole(): String? = prefs.getString("role", null)

    fun isLoggedIn(): Boolean = prefs.contains("username")

    fun logout() = prefs.edit().clear().apply()
}