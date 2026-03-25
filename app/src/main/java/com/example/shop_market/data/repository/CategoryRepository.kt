package com.example.shop_market.data.repository

import com.example.shop_market.data.dao.CategoryDao
import com.example.shop_market.data.entities.Category
import javax.inject.Inject

class CategoryRepository @Inject constructor(private val dao: CategoryDao) {
    fun getAll() = dao.getAll()
    suspend fun insert(c: Category) = dao.insert(c)
    suspend fun update(c: Category) = dao.update(c)
    suspend fun delete(c: Category) = dao.delete(c)
}