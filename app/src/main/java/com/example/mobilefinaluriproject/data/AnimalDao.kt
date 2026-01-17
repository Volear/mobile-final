package com.example.mobilefinaluriproject.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface AnimalDao {
    @Query("SELECT * FROM animals")
    fun getAllAnimals(): List<Animal>
    
    @Query("SELECT * FROM animals WHERE id = :id")
    fun getAnimalById(id: Int): Animal?
    
    @Insert
    fun insertAll(animals: List<Animal>)
}