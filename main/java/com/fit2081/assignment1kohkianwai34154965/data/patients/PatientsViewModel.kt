package com.fit2081.assignment1kohkianwai34154965.data.patients

import android.content.Context
import android.content.Intent
import android.util.Log
import androidx.compose.runtime.collectAsState
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.fit2081.assignment1kohkianwai34154965.HomeScreenActivity
import com.fit2081.assignment1kohkianwai34154965.LoginScreenActivity
import com.fit2081.assignment1kohkianwai34154965.MainActivity
import com.fit2081.assignment1kohkianwai34154965.QuestionnaireActivity
import com.fit2081.assignment1kohkianwai34154965.data.AuthManager
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import java.io.BufferedReader
import java.io.InputStreamReader

class PatientsViewModel (context: Context) : ViewModel() {

    private val repository = PatientsRepository(context = context)

    val allPatients: Flow<List<Patient>> = repository.getAllPatients()

    private val _selectedIDError = MutableStateFlow(false)
    val selectedIDError: StateFlow<Boolean> = _selectedIDError.asStateFlow()

    private val _passwordError = MutableStateFlow(false)
    val passwordError: StateFlow<Boolean> = _passwordError.asStateFlow()

    private val _phoneNumberError = MutableStateFlow(false)
    val phoneNumberError: StateFlow<Boolean> = _phoneNumberError.asStateFlow()

    private val _isNameValid = MutableStateFlow(true)
    val isNameValid: StateFlow<Boolean> = _isNameValid.asStateFlow()

    private val _isPasswordLengthValid = MutableStateFlow(true)
    val isPasswordLengthValid: StateFlow<Boolean> = _isPasswordLengthValid.asStateFlow()

    private val _isPasswordEquivalent = MutableStateFlow(true)
    val isPasswordEquivalent: StateFlow<Boolean> = _isPasswordEquivalent.asStateFlow()

    private val _selectedID = MutableStateFlow("Select your ID")
    val selectedID: StateFlow<String> = _selectedID.asStateFlow()

    private val _password = MutableStateFlow("")
    val password: StateFlow<String> = _password.asStateFlow()

    private val _patientName = MutableStateFlow("")
    val patientName: StateFlow<String> = _patientName.asStateFlow()

    private val _phoneNumber = MutableStateFlow("")
    val phoneNumber: StateFlow<String> = _phoneNumber.asStateFlow()

    private val _confirmPassword = MutableStateFlow("")
    val confirmPassword: StateFlow<String> = _confirmPassword.asStateFlow()

    private val _totalHEIFAScore = MutableStateFlow(0.00)
    val totalHEIFAScore: StateFlow<Double> = _totalHEIFAScore.asStateFlow()

    private val _discretionaryHEIFAScore = MutableStateFlow(0.00)
    val discretionaryHEIFAScore: StateFlow<Double> = _discretionaryHEIFAScore.asStateFlow()

    private val _vegetablesHEIFAScore = MutableStateFlow(0.00)
    val vegetablesHEIFAScore: StateFlow<Double> = _vegetablesHEIFAScore.asStateFlow()

    private val _fruitHEIFAScore = MutableStateFlow(0.00)
    val fruitHEIFAScore: StateFlow<Double> = _fruitHEIFAScore.asStateFlow()

    private val _grainsAndCerealsHEIFAScore = MutableStateFlow(0.00)
    val grainsAndCerealsHEIFAScore: StateFlow<Double> = _grainsAndCerealsHEIFAScore.asStateFlow()

    private val _wholeGrainsHEIFAScore = MutableStateFlow(0.00)
    val wholeGrainsHEIFAScore: StateFlow<Double> = _wholeGrainsHEIFAScore.asStateFlow()

    private val _meatAndAlternativesHEIFAScore = MutableStateFlow(0.00)
    val meatAndAlternativesHEIFAScore: StateFlow<Double> = _meatAndAlternativesHEIFAScore.asStateFlow()

    private val _dairyAndAlternativesHEIFAScore = MutableStateFlow(0.00)
    val dairyAndAlternativesHEIFAScore: StateFlow<Double> = _dairyAndAlternativesHEIFAScore.asStateFlow()

    private val _sodiumHEIFAScore = MutableStateFlow(0.00)
    val sodiumHEIFAScore: StateFlow<Double> = _sodiumHEIFAScore.asStateFlow()

    private val _alcoholHEIFAScore = MutableStateFlow(0.00)
    val alcoholHEIFAScore: StateFlow<Double> = _alcoholHEIFAScore.asStateFlow()

    private val _waterHEIFAScore = MutableStateFlow(0.00)
    val waterHEIFAScore: StateFlow<Double> = _waterHEIFAScore.asStateFlow()

    private val _sugarHEIFAScore = MutableStateFlow(0.00)
    val sugarHEIFAScore: StateFlow<Double> = _sugarHEIFAScore.asStateFlow()

    private val _saturatedFatHEIFAScore = MutableStateFlow(0.00)
    val saturatedFatHEIFAScore: StateFlow<Double> = _saturatedFatHEIFAScore.asStateFlow()

    private val _unsaturatedFatHEIFAScore = MutableStateFlow(0.00)
    val unsaturatedFatHEIFAScore: StateFlow<Double> = _unsaturatedFatHEIFAScore.asStateFlow()

    private val _shareText = MutableStateFlow("")
    val shareText: StateFlow<String> = _shareText

    init {
        loadCsv(context, "data.csv")
    }

    fun updateShareText(score: Double){
        _shareText.value = "My Food Quality Score: ${score}/100"
    }

    fun updateIsPasswordLengthValid(value: Boolean){
        _isPasswordLengthValid.value = value
    }

    fun updateIsPasswordEquivalent(value: Boolean){
        _isPasswordEquivalent.value = value
    }

    fun updateIsNameValid(value: Boolean){
        _isNameValid.value = value
    }

    fun updatePhoneNumberError(value: Boolean){
        _phoneNumberError.value = value
    }

    fun updateSelectedIDError(value: Boolean){
        _selectedIDError.value = value
    }

    fun updatePasswordError(value: Boolean){
        _passwordError.value = value
    }

    fun updateSelectedID(id: String) {
        _selectedID.value = id
    }

    fun updatePassword(password: String) {
        _password.value = password
    }

    fun updatePatientName(name: String) {
        _patientName.value = name
    }

    fun updatePhoneNumber(number: String) {
        _phoneNumber.value = number
    }

    fun updateConfirmPassword(password: String) {
        _confirmPassword.value = password
    }

    fun updateTotalHEIFAScore(score: Double) {
        _totalHEIFAScore.value = score
    }

    fun updateDiscretionaryHEIFAScore(score: Double) {
        _discretionaryHEIFAScore.value = score
    }

    fun updateVegetablesHEIFAScore(score: Double) {
        _vegetablesHEIFAScore.value = score
    }

    fun updateFruitHEIFAScore(score: Double) {
        _fruitHEIFAScore.value = score
    }

    fun updateGrainsAndCerealsHEIFAScore(score: Double) {
        _grainsAndCerealsHEIFAScore.value = score
    }

    fun updateWholeGrainsHEIFAScore(score: Double) {
        _wholeGrainsHEIFAScore.value = score
    }

    fun updateMeatAndAlternativesHEIFAScore(score: Double) {
        _meatAndAlternativesHEIFAScore.value = score
    }

    fun updateDairyAndAlternativesHEIFAScore(score: Double) {
        _dairyAndAlternativesHEIFAScore.value = score
    }

    fun updateSodiumHEIFAScore(score: Double) {
        _sodiumHEIFAScore.value = score
    }

    fun updateAlcoholHEIFAScore(score: Double) {
        _alcoholHEIFAScore.value = score
    }

    fun updateWaterHEIFAScore(score: Double) {
        _waterHEIFAScore.value = score
    }

    fun updateSugarHEIFAScore(score: Double) {
        _sugarHEIFAScore.value = score
    }

    fun updateSaturatedFatHEIFAScore(score: Double) {
        _saturatedFatHEIFAScore.value = score
    }

    fun updateUnsaturatedFatHEIFAScore(score: Double) {
        _unsaturatedFatHEIFAScore.value = score
    }

    fun insert(patient: Patient) = viewModelScope.launch {
        repository.insertPatient(patient)
    }

    fun update(patient: Patient) = viewModelScope.launch {
        repository.updatePatient(patient)
    }

    fun delete(patient: Patient) = viewModelScope.launch {
        repository.deletePatient(patient)
    }

    fun deleteAllPatient() = viewModelScope.launch {
        repository.deleteAllPatients()
    }

    suspend fun getPatientByID(patientID: Int): Patient {
        return repository.getPatientByID(patientID)
    }

    fun setRegisteredToTrue(patientID: Int) = viewModelScope.launch {
        repository.setRegisteredToTrue(patientID)
    }

    fun getUnregisteredID(): Flow<List<Int>>{
        return repository.getUnregisteredID()
    }

    fun getRegisteredID(): Flow<List<Int>>{
        return repository.getRegisteredID()
    }

    fun updatePatientPasswordAndName(newPassword: String, newName: String, patientID: Int) = viewModelScope.launch {
        repository.updatePatientPasswordAndName(newPassword, newName, patientID)
    }

    fun loginAndRedirect(
        selectedID: Int,
        context: Context,
        onComplete: (Intent) -> Unit
    ) =
        viewModelScope.launch {
            val patient = getPatientByID(selectedID)
            val intent = if (patient.hasCompletedQuestionnaire) {
                Intent(context, HomeScreenActivity::class.java)
            } else {
                Intent(context, QuestionnaireActivity::class.java)
            }
            onComplete(intent)
        }


    fun loadCsv(context: Context, fileName: String){
        val sharedPref = context.getSharedPreferences("app_preference", Context.MODE_PRIVATE)
        val isFirstRun = sharedPref.getBoolean("is_first_load_csv", true)

        if(isFirstRun){
            // clear all the previous data
            deleteAllPatient()
            viewModelScope.launch {
                val assets = context.assets
                try{
                    val inputStream = assets.open(fileName)
                    val reader = BufferedReader(InputStreamReader(inputStream))
                    reader.useLines { lines ->
                        lines.drop(1).forEach { line ->
                            val row = line.split(",")

                            val gender = row[2].trim()

                            val patient = Patient(
                                userID = row[1].trim().toInt(),
                                patientPhoneNumber = row[0].trim(),
                                patientName = "Patient_${row[1].trim()}",
                                patientSex = gender,
                                totalHEIFAScore = getScore(row, 3, 4, gender),
                                discretionaryHEIFAScore = getScore(row, 5, 6, gender),
                                vegetablesHEIFAScore = getScore(row, 8, 9, gender),
                                fruitHEIFAScore = getScore(row, 19, 20, gender),
                                grainsAndCerealsHEIFAScore = getScore(row, 29, 30, gender),
                                wholeGrainsHEIFAScore = getScore(row, 33, 34, gender),
                                meatAndAlternativesHEIFAScore = getScore(row, 36, 37, gender),
                                dairyAndAlternativesHEIFAScore = getScore(row, 40, 41, gender),
                                sodiumHEIFAScore = getScore(row, 43, 44, gender),
                                alcoholHEIFAScore = getScore(row, 46, 47, gender),
                                waterHEIFAScore = getScore(row, 49, 50, gender),
                                sugarHEIFAScore = getScore(row, 54, 55, gender),
                                saturatedFatHEIFAScore = getScore(row, 57, 58, gender),
                                unsaturatedFatHEIFAScore = getScore(row, 60, 61, gender),
                                fruitServeSize = row[21].toDouble(),
                                fruitVariationsScore = row[22].toDouble()
                            )

                            insert(patient)
                        }
                    }
                    sharedPref.edit().putBoolean("is_first_load_csv", false).apply()

                } catch (e: Exception) {
                    Log.e("CSVLoader", "An error occurred", e)
                }
            }
        }
    }

    suspend fun loadPatientData(patientID: Int) {
        val patient = repository.getPatientByID(patientID)

        updateSelectedID(patient.userID.toString())
        updatePatientName(patient.patientName)
        updatePhoneNumber(patient.patientPhoneNumber)
        updateTotalHEIFAScore(patient.totalHEIFAScore)
        updateDiscretionaryHEIFAScore(patient.discretionaryHEIFAScore)
        updateVegetablesHEIFAScore(patient.vegetablesHEIFAScore)
        updateFruitHEIFAScore(patient.fruitHEIFAScore)
        updateGrainsAndCerealsHEIFAScore(patient.grainsAndCerealsHEIFAScore)
        updateWholeGrainsHEIFAScore(patient.wholeGrainsHEIFAScore)
        updateMeatAndAlternativesHEIFAScore(patient.meatAndAlternativesHEIFAScore)
        updateDairyAndAlternativesHEIFAScore(patient.dairyAndAlternativesHEIFAScore)
        updateSodiumHEIFAScore(patient.sodiumHEIFAScore)
        updateAlcoholHEIFAScore(patient.alcoholHEIFAScore)
        updateWaterHEIFAScore(patient.waterHEIFAScore)
        updateSugarHEIFAScore(patient.sugarHEIFAScore)
        updateSaturatedFatHEIFAScore(patient.saturatedFatHEIFAScore)
        updateUnsaturatedFatHEIFAScore(patient.unsaturatedFatHEIFAScore)
    }

    fun getScore(row: List<String>, maleIndex: Int, femaleIndex: Int, gender: String): Double{
        return row[if (gender == "Male") maleIndex else femaleIndex].toDouble()
    }

    fun LoginValidation(
        selectedID: String,
        password: String,
        context: Context,
        onLoginSuccess: (Intent) -> Unit,
        onLoginError: (String) -> Unit
    ) {
        if (selectedID == "Select your ID") {
            onLoginError("Please Select an ID")
            updateSelectedIDError(true)
            return
        }

        if (!isAuthorized(selectedID.toInt(), password)) {
            onLoginError("Incorrect Password")
            updatePasswordError(true)
            return
        }

        AuthManager.login(selectedID.toInt())
        loginAndRedirect(
            selectedID = selectedID.toInt(),
            context = context,
            onComplete = { intent ->
                onLoginSuccess(intent)
            }
        )
    }

    fun RegisterValidation(
        selectedID: String,
        name: String,
        phoneNumber: String,
        password: String,
        confirmPassword: String,
        context: Context,
        onRegisterSuccess: (Intent) -> Unit,
        onRegisterError: (String) -> Unit
    ) {
        var isValid = true
        if (selectedID == "Select your ID") {
            updateSelectedIDError(true)
            isValid = false
        }

        if (!isValidName(name)) {
            updateIsNameValid(false)
            isValid = false
        }

        if(password.length < 8){
            updateIsPasswordLengthValid(false)
            isValid = false
        }

        if(password != confirmPassword || password == ""){
            updateIsPasswordEquivalent(false)
            isValid = false
        }

        if(!isValidPhoneNumber(selectedID, phoneNumber)){
            updatePhoneNumberError(true)
            isValid = false
        }

        if(isValid){
            updatePatientPasswordAndName(password, name, selectedID.toInt())
            setRegisteredToTrue(selectedID.toInt())
            onRegisterSuccess(Intent(context, LoginScreenActivity::class.java))
        } else {
            onRegisterError("Incorrect Credentials")
        }
    }

    fun isAuthorized(patientID: Int, password: String): Boolean{
        if(password.isBlank()) return false
        var patient: Patient

        runBlocking {
            var aFlowPatient: Patient = getPatientByID(patientID)
            patient = aFlowPatient
        }

        return patient.patientPassword == password
    }

    fun isValidPhoneNumber(selectedID: String, phoneNumber: String): Boolean {
        if(selectedID == "Select your ID") return false
        var patient: Patient

        runBlocking {
            val aFlowPatient: Patient = getPatientByID(selectedID.toInt())
            patient = aFlowPatient
        }

        return patient.patientPhoneNumber == phoneNumber
    }

    // function to check if the name entered is only letters and spaces
    fun isValidName(name: String): Boolean {
        val regex = Regex("^[A-Za-z ]+\$")
        return regex.matches(name.trim()) && name.isNotBlank()
    }

    fun getMaxScoreForCategory(category: String): Float {
        return when (category) {
            "Water", "Alcohol", "Unsaturated Fats", "Saturated Fats", "Whole Grains", "Grains & Cereals" -> 5f
            else -> 10f
        }
    }


    class PatientsViewModelFactory(context: Context) : ViewModelProvider.Factory {
        private val context = context.applicationContext
        override fun <T: ViewModel> create(modelClass: Class<T>): T =
            PatientsViewModel(context) as T
    }
}