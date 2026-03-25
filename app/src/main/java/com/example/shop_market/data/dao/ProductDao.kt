package com.example.shop_market.data.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.shop_market.data.entities.Product
import kotlinx.coroutines.flow.Flow

@Dao
interface ProductDao {
    @Query("SELECT * FROM product ORDER BY product_id")
    fun getAll(): Flow<List<Product>>

    @Query("SELECT * FROM product WHERE name LIKE '%' || :query || '%'")
    fun search(query: String): Flow<List<Product>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(product: Product)

    @Query("SELECT * FROM product WHERE category_id = :categoryId")
    fun getByCategory(categoryId: Int): Flow<List<Product>>

    @Update
    suspend fun update(product: Product)

    @Delete
    suspend fun delete(product: Product)
}