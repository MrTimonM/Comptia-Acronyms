package com.acronyms.cybersecacronyms.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.acronyms.cybersecacronyms.data.AcronymRepository
import com.acronyms.cybersecacronyms.data.UserPreferences

class MainViewModelFactory(
    private val acronymRepository: AcronymRepository,
    private val userPreferences: UserPreferences
) : ViewModelProvider.Factory {
    
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(MainViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return MainViewModel(acronymRepository, userPreferences) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}

