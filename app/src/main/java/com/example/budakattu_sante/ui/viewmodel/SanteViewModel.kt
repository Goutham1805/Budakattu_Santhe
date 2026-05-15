package com.example.budakattu_sante.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.budakattu_sante.data.local.SanteDatabase
import com.example.budakattu_sante.data.local.entity.Order
import com.example.budakattu_sante.data.local.entity.Product
import com.example.budakattu_sante.data.local.entity.SupplyLog
import com.example.budakattu_sante.data.repository.SanteRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class SanteViewModel(application: Application) : AndroidViewModel(application) {
    private val repository: SanteRepository
    val allProducts: Flow<List<Product>>
    val allSupplyLogs: Flow<List<SupplyLog>>
    val allOrders: Flow<List<Order>>

    private val _isAdmin = MutableStateFlow(false)
    val isAdmin: StateFlow<Boolean> = _isAdmin

    init {
        val dao = SanteDatabase.getDatabase(application).santeDao()
        repository = SanteRepository(dao)
        allProducts = repository.allProducts
        allSupplyLogs = repository.allSupplyLogs
        allOrders = repository.allOrders
        
        // Populate initial data if empty
        viewModelScope.launch {
            allProducts.collect { products ->
                if (products.isEmpty()) {
                    repository.insertProduct(Product(
                        name = "Wild Forest Honey",
                        description = "Pure, unprocessed honey collected from the deep forests of Western Ghats.",
                        imageUrl = "https://images.unsplash.com/photo-1587049352846-4a222e784d38?auto=format&fit=crop&w=400",
                        mspPrice = 450.0,
                        currentStock = 20,
                        unit = "kg",
                        category = "Forest Produce"
                    ))
                    repository.insertProduct(Product(
                        name = "Bamboo Picnic Basket",
                        description = "Hand-woven bamboo baskets by the Soliga tribe, durable and eco-friendly.",
                        imageUrl = "https://images.unsplash.com/photo-1590735204832-519213454b51?auto=format&fit=crop&w=400",
                        mspPrice = 800.0,
                        currentStock = 10,
                        unit = "piece",
                        category = "Craft"
                    ))
                    repository.insertProduct(Product(
                        name = "Wild Amla Candy",
                        description = "Sun-dried wild amla with natural jaggery, rich in Vitamin C.",
                        imageUrl = "https://images.unsplash.com/photo-1621430156023-ef377f0273fd?auto=format&fit=crop&w=400",
                        mspPrice = 200.0,
                        currentStock = 50,
                        unit = "packet",
                        category = "Edible"
                    ))
                }
            }
        }
    }

    fun setAdmin(admin: Boolean) {
        _isAdmin.value = admin
    }

    fun addProduct(product: Product) = viewModelScope.launch {
        repository.insertProduct(product)
    }

    fun addSupplyLog(log: SupplyLog) = viewModelScope.launch {
        repository.insertSupplyLog(log)
    }

    fun placeOrder(order: Order) = viewModelScope.launch {
        try {
            repository.insertOrder(order)
        } catch (e: Exception) {
            // Handle error (e.g., notify UI)
        }
    }
}
