package com.example.budakattu_sante.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "products")
data class Product(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val description: String,
    val audioUrl: String? = null,
    val imageUrl: String,
    val mspPrice: Double,
    val currentStock: Int,
    val unit: String,
    val category: String,
    val isSeasonal: Boolean = true
)
