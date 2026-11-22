package com.example.kel4_pariwisatadigital.data.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import com.example.kel4_pariwisatadigital.data.entity.FavoriteEntity

@Dao
interface FavoriteDao {

    // Mengambil seluruh data favorit
    @Query("SELECT * FROM favorites ORDER BY savedAt DESC")
    suspend fun getAll(): List<FavoriteEntity>

    // Menambahkan destinasi favorit
    @Insert
    suspend fun insert(favorite: FavoriteEntity)

    // Menghapus destinasi favorit
    @Delete
    suspend fun delete(favorite: FavoriteEntity)
}