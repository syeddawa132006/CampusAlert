package com.example.collegealert

data class Assignment(
    val id: Long = System.currentTimeMillis(),
    val title: String,
    val subject: String,
    val dueDate: Long,
    val isDone: Boolean = false
)