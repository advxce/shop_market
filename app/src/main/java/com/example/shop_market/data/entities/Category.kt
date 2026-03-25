package com.example.shop_market.data.entities

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.Date

@Entity(tableName = "category")
data class Category(
    @PrimaryKey(autoGenerate = true) val category_id: Int = 0,
    val name: String,
    val description: String,
    val date: Date
)
