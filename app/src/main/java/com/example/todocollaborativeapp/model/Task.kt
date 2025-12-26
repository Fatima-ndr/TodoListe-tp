package com.example.todocollaborativeapp.model

data class Task(
    val id: Int,
    val title: String,
    val completed: Boolean,
    val assignedTo: String
)