package com.fit2081.assignment1kohkianwai34154965.data.foodIntakes

import android.content.Context
import com.fit2081.assignment1kohkianwai34154965.data.NutriTrackDatabase
import kotlinx.coroutines.flow.Flow

class FoodIntakeRepository(context: Context) {

    private val foodIntakeDao = NutriTrackDatabase.getDatabase(context).foodIntakeDao()

    val allFoodIntake: Flow<List<FoodIntake>> = foodIntakeDao.getAllFoodIntake()

    suspend fun insert(foodIntake: FoodIntake){
        foodIntakeDao.insert(foodIntake)
    }

    suspend fun update(foodIntake: FoodIntake){
        foodIntakeDao.update(foodIntake)
    }

    suspend fun delete(foodIntake: FoodIntake){
        foodIntakeDao.delete(foodIntake)
    }

    suspend fun getFoodIntakeByPatientId(patientID: Int): FoodIntake{
        return foodIntakeDao.getFoodIntakeByPatientID(patientID)
    }

    suspend fun deleteAllFoodIntake(){
        foodIntakeDao.deleteAllFoodIntake()
    }



}