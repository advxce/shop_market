package com.example.shop_market.data.repository

import com.example.shop_market.data.dao.UserDao
import com.example.shop_market.data.entities.User
import javax.inject.Inject

class UserRepository @Inject constructor(private val dao: UserDao) {

    suspend fun login(username: String, password: String): User? = dao.login(username, password)

    suspend fun register(user: User) = dao.register(user)
}