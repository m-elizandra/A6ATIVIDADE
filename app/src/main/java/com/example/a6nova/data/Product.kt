package com.example.a6nova.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "product_table")
data class Product(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0L,
    val description: String,
    val unitPrice: Double
)
