package com.example.fragmentlearn.presentation.favorites

/** Модель одной строки списка. Простой data class - никакой базы данных под ним нет. */
data class FavoriteItem(
    val title: String,
    val subtitle: String
)