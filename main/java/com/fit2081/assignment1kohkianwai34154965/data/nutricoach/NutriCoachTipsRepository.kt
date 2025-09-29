package com.fit2081.assignment1kohkianwai34154965.data.nutricoach

import android.content.Context
import com.fit2081.assignment1kohkianwai34154965.data.NutriTrackDatabase
import kotlinx.coroutines.flow.Flow

class NutriCoachTipsRepository(context: Context) {

    private val nutriCoachTipsDao = NutriTrackDatabase.getDatabase(context).nutriCoachTipsDao()

    fun getAllTips(): Flow<List<NutriCoachTips>> = nutriCoachTipsDao.getAllTips()

    suspend fun insertTips(nutriCoachTips: NutriCoachTips){
        nutriCoachTipsDao.insert(nutriCoachTips)
    }

    fun getTipsByID(patientID: Int): Flow<List<NutriCoachTips>> =
        nutriCoachTipsDao.getTipsByID(patientID)


    suspend fun deleteAllTips(){
        nutriCoachTipsDao.deleteAllTips()
    }
}