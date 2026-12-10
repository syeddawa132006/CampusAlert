package com.example.collegealert

data class Result(
    val id: Long = System.currentTimeMillis(),
    val subject: String,
    val marksObtained: Int,
    val totalMarks: Int
)