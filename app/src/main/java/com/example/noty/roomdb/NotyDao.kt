package com.example.noty.roomdb

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface NotyDao {
    @Insert
    suspend fun insert(noty : Noty)

    @Query("SELECT * FROM noty_table")
     fun getAllNoty() : LiveData<List<Noty>>
}