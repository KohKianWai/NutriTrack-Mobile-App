package com.fit2081.assignment1kohkianwai34154965.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.fit2081.assignment1kohkianwai34154965.data.foodIntakes.FoodIntake
import com.fit2081.assignment1kohkianwai34154965.data.foodIntakes.FoodIntakeDao
import com.fit2081.assignment1kohkianwai34154965.data.nutricoach.NutriCoachTips
import com.fit2081.assignment1kohkianwai34154965.data.nutricoach.NutriCoachTipsDao
import com.fit2081.assignment1kohkianwai34154965.data.patients.Patient
import com.fit2081.assignment1kohkianwai34154965.data.patients.PatientDao

@Database(entities = [Patient::class, FoodIntake::class, NutriCoachTips::class], version = 4, exportSchema = false)
abstract class NutriTrackDatabase: RoomDatabase() {

    abstract fun patientDao(): PatientDao
    abstract fun foodIntakeDao(): FoodIntakeDao
    abstract fun nutriCoachTipsDao(): NutriCoachTipsDao

    companion object{
        @Volatile
        private var Instance: NutriTrackDatabase? = null

        fun getDatabase(context: Context): NutriTrackDatabase {
            return Instance ?: synchronized(this) {
                Room.databaseBuilder(context, NutriTrackDatabase::class.java, "nutritrack_database")
                    .fallbackToDestructiveMigration()
                    .build()
                    .also { Instance = it }
            }
        }
    }
}