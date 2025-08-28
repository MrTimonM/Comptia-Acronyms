package com.acronyms.cybersecacronyms.ui

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.acronyms.cybersecacronyms.data.Acronym
import com.acronyms.cybersecacronyms.data.AcronymRepository
import com.acronyms.cybersecacronyms.data.UserPreferences
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class MainViewModel(
    private val acronymRepository: AcronymRepository,
    private val userPreferences: UserPreferences
) : ViewModel() {
    
    private val _acronyms = MutableStateFlow<List<Acronym>>(emptyList())
    val acronyms: StateFlow<List<Acronym>> = _acronyms.asStateFlow()
    
    private val _currentAcronymIndex = MutableStateFlow(0)
    val currentAcronymIndex: StateFlow<Int> = _currentAcronymIndex.asStateFlow()
    
    private val _showDefinition = MutableStateFlow(true)
    val showDefinition: StateFlow<Boolean> = _showDefinition.asStateFlow()
    
    private val _showScenario = MutableStateFlow(true)
    val showScenario: StateFlow<Boolean> = _showScenario.asStateFlow()
    
    private val _quizTimer = MutableStateFlow(10)
    val quizTimer: StateFlow<Int> = _quizTimer.asStateFlow()
    
    private val _selectedTheme = MutableStateFlow("dracula")
    val selectedTheme: StateFlow<String> = _selectedTheme.asStateFlow()
    
    private val _isQuizMode = MutableStateFlow(false)
    val isQuizMode: StateFlow<Boolean> = _isQuizMode.asStateFlow()
    
    private val _quizQuestion = MutableStateFlow<Acronym?>(null)
    val quizQuestion: StateFlow<Acronym?> = _quizQuestion.asStateFlow()
    
    private val _showQuizAnswer = MutableStateFlow(false)
    val showQuizAnswer: StateFlow<Boolean> = _showQuizAnswer.asStateFlow()
    
    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()
    
    private val _filteredAcronyms = MutableStateFlow<List<Acronym>>(emptyList())
    val filteredAcronyms: StateFlow<List<Acronym>> = _filteredAcronyms.asStateFlow()
    
    private val _favoriteAcronyms = MutableStateFlow<List<Acronym>>(emptyList())
    val favoriteAcronyms: StateFlow<List<Acronym>> = _favoriteAcronyms.asStateFlow()
    
    init {
        Log.d("MainViewModel", "Initializing MainViewModel")
        loadAcronyms()
        loadUserPreferences()
    }
    
    private fun loadAcronyms() {
        Log.d("MainViewModel", "Starting to load acronyms")
        viewModelScope.launch {
            val loadedAcronyms = acronymRepository.loadAcronyms()
            Log.d("MainViewModel", "Loaded ${loadedAcronyms.size} acronyms")
            _acronyms.value = loadedAcronyms
            _filteredAcronyms.value = loadedAcronyms
            _favoriteAcronyms.value = loadedAcronyms.filter { it.isFavorite }
        }
    }
    
    private fun loadUserPreferences() {
        Log.d("MainViewModel", "Starting to load user preferences")
        viewModelScope.launch {
            userPreferences.showDefinition.collect { show ->
                Log.d("MainViewModel", "Show definition preference: $show")
                _showDefinition.value = show
            }
        }
        viewModelScope.launch {
            userPreferences.showScenario.collect { show ->
                Log.d("MainViewModel", "Show scenario preference: $show")
                _showScenario.value = show
            }
        }
        viewModelScope.launch {
            userPreferences.quizTimer.collect { timer ->
                Log.d("MainViewModel", "Quiz timer preference: $timer")
                _quizTimer.value = timer
            }
        }
        viewModelScope.launch {
            userPreferences.selectedTheme.collect { theme ->
                Log.d("MainViewModel", "Selected theme preference: $theme")
                _selectedTheme.value = theme
            }
        }
    }
    
    fun nextAcronym() {
        if (_acronyms.value.isNotEmpty()) {
            _currentAcronymIndex.value = (_currentAcronymIndex.value + 1) % _acronyms.value.size
        }
    }
    
    fun previousAcronym() {
        if (_acronyms.value.isNotEmpty()) {
            _currentAcronymIndex.value = if (_currentAcronymIndex.value > 0) {
                _currentAcronymIndex.value - 1
            } else {
                _acronyms.value.size - 1
            }
        }
    }
    
    fun toggleFavorite(acronym: Acronym) {
        val updatedAcronyms = _acronyms.value.map { 
            if (it.shortForm == acronym.shortForm) it.copy(isFavorite = !it.isFavorite) else it 
        }
        _acronyms.value = updatedAcronyms
        _filteredAcronyms.value = updatedAcronyms.filter { 
            it.shortForm.contains(_searchQuery.value, ignoreCase = true) 
        }
        _favoriteAcronyms.value = updatedAcronyms.filter { it.isFavorite }
    }
    
    fun updateShowDefinition(show: Boolean) {
        viewModelScope.launch {
            userPreferences.updateShowDefinition(show)
            _showDefinition.value = show
        }
    }
    
    fun updateShowScenario(show: Boolean) {
        viewModelScope.launch {
            userPreferences.updateShowScenario(show)
            _showScenario.value = show
        }
    }
    
    fun updateQuizTimer(seconds: Int) {
        viewModelScope.launch {
            userPreferences.updateQuizTimer(seconds)
            _quizTimer.value = seconds
        }
    }
    
    fun updateSelectedTheme(theme: String) {
        viewModelScope.launch {
            userPreferences.updateSelectedTheme(theme)
            _selectedTheme.value = theme
        }
    }
    
    fun startQuiz() {
        if (_acronyms.value.isNotEmpty()) {
            _isQuizMode.value = true
            _showQuizAnswer.value = false
            generateQuizQuestion()
        }
    }
    
    fun stopQuiz() {
        _isQuizMode.value = false
        _showQuizAnswer.value = false
        _quizQuestion.value = null
    }
    
    private fun generateQuizQuestion() {
        if (_acronyms.value.isNotEmpty()) {
            val availableAcronyms = _acronyms.value.filter { !it.isFavorite }
            if (availableAcronyms.isNotEmpty()) {
                _quizQuestion.value = availableAcronyms.random()
            } else {
                // If no non-favorite acronyms, use all acronyms
                _quizQuestion.value = _acronyms.value.random()
            }
        }
    }
    
    fun showQuizAnswer() {
        _showQuizAnswer.value = true
    }
    
    fun nextQuizQuestion() {
        _showQuizAnswer.value = false
        generateQuizQuestion()
    }
    
    fun updateSearchQuery(query: String) {
        _searchQuery.value = query
        if (query.isEmpty()) {
            _filteredAcronyms.value = _acronyms.value
        } else {
            _filteredAcronyms.value = _acronyms.value.filter { 
                it.shortForm.contains(query, ignoreCase = true) ||
                it.fullForm.contains(query, ignoreCase = true)
            }
        }
    }
}
