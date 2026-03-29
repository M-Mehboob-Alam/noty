package com.example.noty.repository

import androidx.lifecycle.LiveData
import com.example.noty.roomdb.Noty
import com.example.noty.roomdb.NotyDao

class NotyRepository(private val notyDao : NotyDao) {
    val getAllNotes : LiveData<List<Noty>> =  notyDao.getAllNoty()

    suspend fun insertNote(noty : Noty){
      return  notyDao.insert(noty)
    }

}