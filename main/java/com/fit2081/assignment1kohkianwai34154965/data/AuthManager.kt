package com.fit2081.assignment1kohkianwai34154965.data

import android.content.Context
import android.content.SharedPreferences
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf

object AuthManager {
    private val pref_name = "auth_manager"
    private val key_user_ID = "user_id"
    private val _userId: MutableState<Int?> = mutableStateOf(null)
    private lateinit var sharedPrefs: SharedPreferences

    fun init(context: Context) {
        sharedPrefs = context.getSharedPreferences(pref_name, Context.MODE_PRIVATE)
        val storedId = sharedPrefs.getInt(key_user_ID, -1)
        _userId.value = if (storedId != -1) storedId else null
    }

    fun login(userID: Int) {
        _userId.value = userID
        sharedPrefs.edit().putInt(key_user_ID, userID).apply()
    }

    fun logout() {
        _userId.value = null
        sharedPrefs.edit().remove(key_user_ID).apply()
    }

    fun getPatientID(): Int? {
        return _userId.value
    }
}