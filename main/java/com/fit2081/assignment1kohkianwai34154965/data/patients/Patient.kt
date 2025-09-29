package com.fit2081.assignment1kohkianwai34154965.data.patients

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "patients")
data class Patient(
    @PrimaryKey(autoGenerate = false)
    val userID: Int = 0,
    val patientPhoneNumber: String,
    val patientName: String,
    val patientSex: String,
    val patientPassword: String = "12345",
    val isRegistered: Boolean = false,
    val hasCompletedQuestionnaire: Boolean = false,
    // food score
    val totalHEIFAScore: Double,
    val discretionaryHEIFAScore: Double,
    val vegetablesHEIFAScore: Double,
    val fruitHEIFAScore: Double,
    val grainsAndCerealsHEIFAScore: Double,
    val wholeGrainsHEIFAScore: Double,
    val meatAndAlternativesHEIFAScore: Double,
    val dairyAndAlternativesHEIFAScore: Double,
    val sodiumHEIFAScore: Double,
    val alcoholHEIFAScore: Double,
    val waterHEIFAScore: Double,
    val sugarHEIFAScore: Double,
    val saturatedFatHEIFAScore: Double,
    val unsaturatedFatHEIFAScore: Double,

    val fruitServeSize: Double,
    val fruitVariationsScore: Double
)
