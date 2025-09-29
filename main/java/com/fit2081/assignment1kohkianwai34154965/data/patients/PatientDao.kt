package com.fit2081.assignment1kohkianwai34154965.data.patients

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface PatientDao {

    @Insert
    suspend fun insert(patient: Patient)

    @Update
    suspend fun update(patient: Patient)

    @Delete
    suspend fun delete(patient: Patient)

    @Query("DELETE FROM patients")
    suspend fun deleteAllPatients()

    @Query("SELECT * FROM patients")
    fun getAllPatients(): Flow<List<Patient>>

    @Query("SELECT * FROM patients WHERE userID = :userID")
    suspend fun getPatientByID(userID: Int): Patient

    @Query("UPDATE patients SET isRegistered = 1 WHERE userID = :userID")
    suspend fun setRegisteredToTrue(userID: Int)

    @Query("SELECT userID FROM patients WHERE isRegistered = false")
    fun getUnregisteredID(): Flow<List<Int>>

    @Query("SELECT userID FROM patients WHERE isRegistered = 1")
    fun getRegisteredID(): Flow<List<Int>>

    @Query("UPDATE patients SET patientPassword = :newPassword, patientName = :newName WHERE userID = :userID")
    suspend fun updatePatientPasswordAndName(newPassword: String, newName: String, userID: Int)

    @Query("UPDATE patients SET hasCompletedQuestionnaire = 1 WHERE userID = :userID")
    suspend fun setHasCompletedQuestionnaireToTrue(userID: Int)

    @Query("SELECT AVG(totalHEIFAScore) as averageMark FROM patients WHERE patientSex = :gender")
    suspend fun getAverageMarkByGender(gender: String): Double
}