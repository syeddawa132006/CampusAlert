package com.example.collegealert

data class TimeTableEntry(
    val id: Long = System.currentTimeMillis(),
    val day: String,
    val subject: String,
    val room: String,
    val time: String
)