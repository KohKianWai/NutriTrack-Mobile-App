package com.fit2081.assignment1kohkianwai34154965.data.foodIntakes

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface FoodIntakeDao {

    @Insert
    suspend fun insert(foodIntake: FoodIntake)

    @Update
    suspend fun update(foodIntake: FoodIntake)

    @Delete
    suspend fun delete(foodIntake: FoodIntake)

    @Query("SELECT * FROM food_intakes")
    fun getAllFoodIntake(): Flow<List<FoodIntake>>

    @Query("DELETE FROM food_intakes")
    suspend fun deleteAllFoodIntake()

    @Query("SELECT * FROM food_intakes WHERE patientId = :patientID")
    suspend fun getFoodIntakeByPatientID(patientID: Int): FoodIntake

}