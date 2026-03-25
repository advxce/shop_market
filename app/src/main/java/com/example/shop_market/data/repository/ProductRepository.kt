package com.example.shop_market.data.repository

import com.example.shop_market.data.dao.ProductDao
import com.example.shop_market.data.entities.Product
import jakarta.inject.Inject

class ProductRepository @Inject constructor(
    private val dao: ProductDao
) {
    fun getAll() = dao.getAll()
    fun getByCategory(categoryId: Int) = dao.getByCategory(categoryId)
    suspend fun insert(product: Product) = dao.insert(product)
    suspend fun update(product: Product) = dao.update(product)
    suspend fun delete(product: Product) = dao.delete(product)
}