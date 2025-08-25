package com.example.parciali.ui

enum class FilterField { ALL, NAME, CITY }


data class UserFilters(
    val query: String = "",
    val field: FilterField = FilterField.ALL
)