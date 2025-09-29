package com.fit2081.assignment1kohkianwai34154965.data.nutricoach

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface NutriCoachTipsDao {

    @Query("SELECT * FROM nutricoach_tips ")
    fun getAllTips(): Flow<List<NutriCoachTips>>

    @Insert
    suspend fun insert(nutriCoachTips: NutriCoachTips)

    @Query("SELECT * FROM nutricoach_tips WHERE patientId = :patientID")
    fun getTipsByID(patientID: Int): Flow<List<NutriCoachTips>>

    @Query("DELETE FROM nutricoach_tips")
    suspend fun deleteAllTips()
}