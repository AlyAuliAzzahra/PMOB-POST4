package com.alya.pmob_post4

import android.content.Context

class WargaRepository(context: Context) {
    private val database = DatabaseWarga.getDatabase(context)
    private val wargaDao = database.wargaDao()
    private val executor = AppExecutor()

    fun insert(warga: Warga) {
        executor.diskIO.execute {
            wargaDao.insertWarga(warga)
        }
    }

    fun getAll(): List<Warga> {
        return wargaDao.getAllWarga()
    }

    fun deleteAll() {
        executor.diskIO.execute {
            wargaDao.deleteAll()
        }
    }

}
