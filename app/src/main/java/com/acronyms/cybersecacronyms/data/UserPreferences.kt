package com.acronyms.cybersecacronyms.data

import android.content.Context
import android.util.Log
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import androidx.datastore.preferences.core.edit
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "user_preferences")

class UserPreferences(private val context: Context) {

    companion object {
        private val SHOW_DEFINITION = booleanPreferencesKey("show_definition")
        private val SHOW_SCENARIO = booleanPreferencesKey("show_scenario")
        private val QUIZ_TIMER = intPreferencesKey("quiz_timer")
        private val SELECTED_THEME = stringPreferencesKey("selected_theme")
    }

    val showDefinition: Flow<Boolean> = context.dataStore.data.map { preferences ->
        val value = preferences[SHOW_DEFINITION] ?: true
        Log.d("UserPreferences", "Show definition: $value")
        value
    }

    val showScenario: Flow<Boolean> = context.dataStore.data.map { preferences ->
        val value = preferences[SHOW_SCENARIO] ?: true
        Log.d("UserPreferences", "Show scenario: $value")
        value
    }

    val quizTimer: Flow<Int> = context.dataStore.data.map { preferences ->
        val value = preferences[QUIZ_TIMER] ?: 10
        Log.d("UserPreferences", "Quiz timer: $value")
        value
    }

    val selectedTheme: Flow<String> = context.dataStore.data.map { preferences ->
        val value = preferences[SELECTED_THEME] ?: "dracula"
        Log.d("UserPreferences", "Selected theme: $value")
        value
    }

    suspend fun updateShowDefinition(show: Boolean) {
        Log.d("UserPreferences", "Updating show definition to: $show")
        context.dataStore.edit { preferences ->
            preferences[SHOW_DEFINITION] = show
        }
    }

    suspend fun updateShowScenario(show: Boolean) {
        Log.d("UserPreferences", "Updating show scenario to: $show")
        context.dataStore.edit { preferences ->
            preferences[SHOW_SCENARIO] = show
        }
    }

    suspend fun updateQuizTimer(seconds: Int) {
        Log.d("UserPreferences", "Updating quiz timer to: $seconds")
        context.dataStore.edit { preferences ->
            preferences[QUIZ_TIMER] = seconds
        }
    }

    suspend fun updateSelectedTheme(theme: String) {
        Log.d("UserPreferences", "Updating selected theme to: $theme")
        context.dataStore.edit { preferences ->
            preferences[SELECTED_THEME] = theme
        }
    }
}
