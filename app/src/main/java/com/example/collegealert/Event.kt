package com.example.collegealert

data class Event(
    val id: Long = System.currentTimeMillis(),
    val title: String,
    val location: String,
    val dateTime: Long,
    val category: String = "General"
)