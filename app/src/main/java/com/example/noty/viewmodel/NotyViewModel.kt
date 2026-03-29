package com.example.noty.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.noty.repository.NotyRepository
import com.example.noty.roomdb.Noty
import kotlinx.coroutines.launch

class NotyViewModel(private val repository : NotyRepository )
    : ViewModel() {
        val allNotes : LiveData<List<Noty>> = repository.getAllNotes

    fun insert(noty : Noty)  = viewModelScope.launch {
        repository.insertNote(noty)
    }
}