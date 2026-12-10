package com.example.collegealert

data class Resource(
    val id: Long = System.currentTimeMillis(),
    val title: String,
    val description: String,
    val link: String = ""
)