package com.example.budakattu_sante.data.repository

import com.example.budakattu_sante.data.local.dao.SanteDao
import com.example.budakattu_sante.data.local.entity.Order
import com.example.budakattu_sante.data.local.entity.Product
import com.example.budakattu_sante.data.local.entity.SupplyLog
import kotlinx.coroutines.flow.Flow

class SanteRepository(private val santeDao: SanteDao) {
    val allProducts: Flow<List<Product>> = santeDao.getAllProducts()
    val allSupplyLogs: Flow<List<SupplyLog>> = santeDao.getAllSupplyLogs()
    val allOrders: Flow<List<Order>> = santeDao.getAllOrders()

    suspend fun insertProduct(product: Product) = santeDao.insertProduct(product)
    suspend fun insertSupplyLog(log: SupplyLog) = santeDao.insertSupplyLog(log)
    suspend fun insertOrder(order: Order) {
        val product = santeDao.getProductById(order.productId)
        if (product != null && product.currentStock >= order.quantity) {
            santeDao.insertOrder(order)
            santeDao.updateProduct(product.copy(currentStock = product.currentStock - order.quantity))
        } else {
            throw Exception("Out of stock or invalid product")
        }
    }
}
