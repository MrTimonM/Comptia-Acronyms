package com.acronyms.cybersecacronyms.data

data class Acronym(
    val shortForm: String,
    val fullForm: String,
    val definition: String,
    val scenario: String,
    var isFavorite: Boolean = false
)

