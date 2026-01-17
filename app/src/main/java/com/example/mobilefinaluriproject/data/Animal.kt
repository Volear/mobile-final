package com.example.mobilefinaluriproject.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "animals")
data class Animal(
    @PrimaryKey
    val id: Int,
    val name: String,
    val category: String,
    val description: String,
    val habitat: String,
    val emoji: String
)