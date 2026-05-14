package com.hallisanthe.digital.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "products")
data class Product(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val name: String,
    val price: Double,
    val category: String,
    val imagePath: String,
    val description: String = "",
    val artisanName: String = "Local Artisan",
    val createdAt: Long = System.currentTimeMillis()
)
