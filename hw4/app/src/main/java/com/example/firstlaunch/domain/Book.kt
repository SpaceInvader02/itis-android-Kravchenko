package com.example.firstlaunch.domain

import java.time.LocalDate

data class Book(
    val id: Int,
    val title: String,
    val publishedOn: LocalDate,
)
