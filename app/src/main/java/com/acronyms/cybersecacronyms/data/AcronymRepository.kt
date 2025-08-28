package com.acronyms.cybersecacronyms.data

import android.content.Context
import android.util.Log
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class AcronymRepository(private val context: Context) {

    suspend fun loadAcronyms(): List<Acronym> = withContext(Dispatchers.IO) {
        try {
            Log.d("AcronymRepository", "Starting to load acronyms from assets")
            val jsonString = context.assets.open("acronyms.json").bufferedReader().use { it.readText() }
            Log.d("AcronymRepository", "JSON loaded, length: ${jsonString.length}")
            
            val gson = Gson()
            val type = object : TypeToken<Map<String, AcronymData>>() {}.type
            val acronymsMap: Map<String, AcronymData> = gson.fromJson(jsonString, type)
            Log.d("AcronymRepository", "Parsed ${acronymsMap.size} acronyms")

            val acronyms = acronymsMap.map { (shortForm, data) ->
                Acronym(
                    shortForm = shortForm,
                    fullForm = data.full_form,
                    definition = data.definition,
                    scenario = data.scenario
                )
            }.sortedBy { it.shortForm }
            
            Log.d("AcronymRepository", "Successfully loaded ${acronyms.size} acronyms")
            acronyms
        } catch (e: Exception) {
            Log.e("AcronymRepository", "Error loading acronyms", e)
            e.printStackTrace()
            emptyList()
        }
    }

    private data class AcronymData(
        val full_form: String,
        val definition: String,
        val scenario: String
    )
}
