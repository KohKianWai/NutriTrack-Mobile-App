package com.fit2081.assignment1kohkianwai34154965.data.nutricoach

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey
import com.fit2081.assignment1kohkianwai34154965.data.patients.Patient

@Entity(tableName = "nutricoach_tips")
data class NutriCoachTips(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val patientId: Int,
    val content: String
)
