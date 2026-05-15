package com.example.budakattu_sante.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "supply_logs")
data class SupplyLog(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val productId: Int,
    val familyName: String,
    val quantity: Double,
    val date: Long = System.currentTimeMillis(),
    val location: String? = null
)
