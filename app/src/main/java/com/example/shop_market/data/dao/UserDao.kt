package com.example.shop_market.data.dao

import androidx.room.*
import com.example.shop_market.data.entities.User

@Dao
interface UserDao {
    @Query("SELECT * FROM users WHERE username = :username AND password = :password")
    suspend fun login(username: String, password: String): User?

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun register(user: User)

    @Query("SELECT * FROM users")
    suspend fun getAll(): List<User>
}