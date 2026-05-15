package com.example.budakattu_sante.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.budakattu_sante.data.local.dao.SanteDao
import com.example.budakattu_sante.data.local.entity.Order
import com.example.budakattu_sante.data.local.entity.Product
import com.example.budakattu_sante.data.local.entity.SupplyLog

@Database(entities = [Product::class, SupplyLog::class, Order::class], version = 1, exportSchema = false)
abstract class SanteDatabase : RoomDatabase() {
    abstract fun santeDao(): SanteDao

    companion object {
        @Volatile
        private var INSTANCE: SanteDatabase? = null

        fun getDatabase(context: Context): SanteDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    SanteDatabase::class.java,
                    "sante_database"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
