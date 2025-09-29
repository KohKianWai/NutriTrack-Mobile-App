package com.fit2081.assignment1kohkianwai34154965.data.foodIntakes

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey
import com.fit2081.assignment1kohkianwai34154965.data.patients.Patient

@Entity (tableName = "food_intakes", foreignKeys = [ForeignKey(
    entity = Patient::class,
    parentColumns = ["userID"],
    childColumns = ["patientId"],
    onDelete = ForeignKey.CASCADE
)])
data class FoodIntake(

    @PrimaryKey(autoGenerate = true)
    val foodIntakeID: Int = 0,
    val patientId: Int, // Foreign key to Patient.userID
    // Food categories
    val fruits: Boolean = false,
    val vegetables: Boolean = false,
    val grains: Boolean = false,
    val redMeat: Boolean = false,
    val seafood: Boolean = false,
    val poultry: Boolean = false,
    val fish: Boolean = false,
    val eggs: Boolean = false,
    val nutsOrSeeds: Boolean = false,
    // personal information
    val persona: String = "",
    val mealTime: String = "00:00",
    val sleepTime: String = "00:00",
    val wakeTime: String = "00:00"
)
