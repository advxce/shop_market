package com.example.shop_market.data

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.example.shop_market.data.dao.CategoryDao
import com.example.shop_market.data.dao.ProductDao
import com.example.shop_market.data.dao.UserDao
import com.example.shop_market.data.entities.Category
import com.example.shop_market.data.entities.Product
import com.example.shop_market.data.entities.User
import com.example.shop_market.data.utils.Converters


@Database(
    entities = [
        Category::class,
        Product::class,
        User::class
    ],
    version = 1
)
@TypeConverters(Converters::class)
abstract class StoreDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao
    abstract fun categoryDao(): CategoryDao
    abstract fun productDao(): ProductDao
}