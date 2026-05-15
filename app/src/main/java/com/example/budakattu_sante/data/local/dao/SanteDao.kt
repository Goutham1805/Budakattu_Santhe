package com.example.budakattu_sante.data.local.dao

import androidx.room.*
import com.example.budakattu_sante.data.local.entity.Order
import com.example.budakattu_sante.data.local.entity.Product
import com.example.budakattu_sante.data.local.entity.SupplyLog
import kotlinx.coroutines.flow.Flow

@Dao
interface SanteDao {
    @Query("SELECT * FROM products")
    fun getAllProducts(): Flow<List<Product>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertProduct(product: Product)

    @Update
    suspend fun updateProduct(product: Product)

    @Delete
    suspend fun deleteProduct(product: Product)

    @Query("SELECT * FROM supply_logs ORDER BY date DESC")
    fun getAllSupplyLogs(): Flow<List<SupplyLog>>

    @Insert
    suspend fun insertSupplyLog(log: SupplyLog)

    @Query("SELECT * FROM orders ORDER BY orderDate DESC")
    fun getAllOrders(): Flow<List<Order>>

    @Insert
    suspend fun insertOrder(order: Order)

    @Query("SELECT * FROM products WHERE id = :productId")
    suspend fun getProductById(productId: Int): Product?
}
