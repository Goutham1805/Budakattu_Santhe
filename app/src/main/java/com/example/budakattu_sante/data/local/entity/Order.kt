package com.example.budakattu_sante.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "orders")
data class Order(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val productId: Int,
    val buyerName: String,
    val quantity: Int,
    val orderDate: Long = System.currentTimeMillis(),
    val status: String = "PENDING" // PENDING, COMPLETED, CANCELLED
)
