package com.alya.pmob_post4

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Delete

@Dao
interface WargaDao {

    // Menyimpan 1 data warga
    @Insert
    fun insertWarga(warga: Warga)

    // Mengambil semua data warga
    @Query("SELECT * FROM warga ORDER BY id ASC")
    fun getAllWarga(): List<Warga>

    // Menghapus semua data warga
    @Query("DELETE FROM warga")
    fun deleteAll()

    // Menghapus 1 data tertentu
    @Delete
    fun deleteWarga(warga: Warga)
}
