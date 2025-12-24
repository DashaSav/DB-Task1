package com.example.db_task1.data.db.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "flowers")
data class FlowerEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int,
    val type: String,
    val color: String,
    val price: Double,
    val count: Int = 100,
)
