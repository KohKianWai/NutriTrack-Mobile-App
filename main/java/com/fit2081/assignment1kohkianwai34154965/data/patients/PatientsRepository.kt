package com.fit2081.assignment1kohkianwai34154965.data.patients

import android.content.Context
import com.fit2081.assignment1kohkianwai34154965.data.NutriTrackDatabase
import kotlinx.coroutines.flow.Flow

class PatientsRepository(context: Context) {

    private val patientDao = NutriTrackDatabase.getDatabase(context).patientDao()

    suspend fun insertPatient(patient: Patient){
        patientDao.insert(patient)
    }

    suspend fun updatePatient(patient: Patient){
        patientDao.update(patient)
    }

    suspend fun deletePatient(patient: Patient){
        patientDao.delete(patient)
    }

    suspend fun getPatientByID(patientID: Int): Patient{
        return patientDao.getPatientByID(patientID)
    }

    suspend fun deleteAllPatients(){
        patientDao.deleteAllPatients()
    }

    suspend fun setRegisteredToTrue(patientID: Int){
        patientDao.setRegisteredToTrue(patientID)
    }

    fun getUnregisteredID(): Flow<List<Int>>{
        return patientDao.getUnregisteredID()
    }

    fun getRegisteredID(): Flow<List<Int>>{
        return patientDao.getRegisteredID()
    }

    fun getAllPatients(): Flow<List<Patient>> = patientDao.getAllPatients()

    suspend fun updatePatientPasswordAndName(newPassword: String, newName: String, patientID: Int){
        patientDao.updatePatientPasswordAndName(newPassword, newName, patientID)
    }

    suspend fun setHasCompletedQuestionnaireToTrue(patientID: Int){
        patientDao.setHasCompletedQuestionnaireToTrue(patientID)
    }

    suspend fun getAverageMarkByGender(gender: String): Double{
        return patientDao.getAverageMarkByGender(gender)
    }

}