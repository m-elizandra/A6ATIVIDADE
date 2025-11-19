package com.example.a6nova.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface ProductDao {

    @Query("SELECT * FROM product_table ORDER BY description")
    suspend fun loadProducts(): List<Product>

    @Insert
    suspend fun addProduct(product: Product)
}
