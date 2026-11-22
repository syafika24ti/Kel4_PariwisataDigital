package com.example.kel4_pariwisatadigital.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "favorites")
data class FavoriteEntity(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val destinationName: String,
    val location: String,
    val rating: String,
    val imageUrl: String,

    val savedAt: Long = System.currentTimeMillis()
)