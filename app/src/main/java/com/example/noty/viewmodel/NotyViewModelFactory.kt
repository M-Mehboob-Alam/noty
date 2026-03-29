package com.example.noty.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.noty.repository.NotyRepository


class NotyViewModelFactory(private val repository: NotyRepository)
    : ViewModelProvider.Factory{

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(NotyViewModel::class.java)){
            @Suppress("UNCHECKED_CAST")
            return NotyViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")

    }
}