package com.fit2081.assignment1kohkianwai34154965.data.settings

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.fit2081.assignment1kohkianwai34154965.BuildConfig
import com.fit2081.assignment1kohkianwai34154965.data.network.UiState
import com.fit2081.assignment1kohkianwai34154965.data.patients.Patient
import com.fit2081.assignment1kohkianwai34154965.data.patients.PatientsRepository
import com.google.ai.client.generativeai.GenerativeModel
import com.google.ai.client.generativeai.type.content
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class SettingsViewModel (context: Context): ViewModel() {

    private val patientRepository = PatientsRepository(context =  context)

    private val _patientID = MutableStateFlow("Select your ID")
    val patientID: StateFlow<String> = _patientID.asStateFlow()

    private val _patientName = MutableStateFlow("")
    val patientName: StateFlow<String> = _patientName.asStateFlow()

    private val _phoneNumber = MutableStateFlow("")
    val phoneNumber: StateFlow<String> = _phoneNumber.asStateFlow()

    private val _clinicianKey = MutableStateFlow("")
    val clinicianKey: StateFlow<String> = _clinicianKey.asStateFlow()

    private val _averageHEIFAScoreMale = MutableStateFlow(0.00)
    val averageHEIFAScoreMale: StateFlow<Double> = _averageHEIFAScoreMale.asStateFlow()

    private val _averageHEIFAScoreFemale = MutableStateFlow(0.00)
    val averageHEIFAScoreFemale: StateFlow<Double> = _averageHEIFAScoreFemale.asStateFlow()

    private val _uiState: MutableStateFlow<UiState> =
        MutableStateFlow(UiState.Initial)

    val uiState: StateFlow<UiState> = _uiState.asStateFlow()

    private val _result: MutableStateFlow<String> = MutableStateFlow("")
    val result: StateFlow<String> = _result.asStateFlow()

    private val generativeModel = GenerativeModel(
        modelName = "gemini-1.5-flash",
        apiKey = BuildConfig.apiKey
    )

    init {
        getMaleAverageMark()
        getFemaleAverageMark()
    }

    fun updatePatientID(id: String) {
        _patientID.value = id
    }

    fun updatePatientName(name: String) {
        _patientName.value = name
    }

    fun updatePhoneNumber(number: String) {
        _phoneNumber.value = number
    }

    fun updateClinicianKey(key: String){
        _clinicianKey.value = key
    }

    fun getMaleAverageMark() = viewModelScope.launch {
        _averageHEIFAScoreMale.value = patientRepository.getAverageMarkByGender("Male")
    }

    fun getFemaleAverageMark() = viewModelScope.launch {
        _averageHEIFAScoreFemale.value = patientRepository.getAverageMarkByGender("Female")
    }

    fun updateResult(result: String){
        _result.value = result
    }

    fun sendDataToAI() = viewModelScope.launch {
        patientRepository.getAllPatients().collect{ patient ->
            sendPromptWithData(patient)
        }
    }

    fun sendPromptWithData(patients: List<Patient>){
        _uiState.value = UiState.Loading
        val patientsStringData = getPatientsDataAsString(patients)
        val prompt = buildString {
            appendLine("Below is a list of patient records")
            appendLine("Please identify 3 interesting patterns or insights in the data. " +
                    "Please restrict each pattern to around 50 words maximum")
            appendLine("These insights should be separated by newline")
            appendLine(patientsStringData)
        }

        viewModelScope.launch(Dispatchers.IO) {
            try {
                val response = generativeModel.generateContent(
                    content {
                        text(prompt)
                    }
                )
                response.text?.let { outputContent ->
                    _uiState.value = UiState.Success(outputContent)
                }
            } catch (e: Exception) {
                _uiState.value = UiState.Error(e.localizedMessage ?: "")
            }
        }
    }

    fun getPatientsDataAsString(patients: List<Patient>): String {
        val builder = StringBuilder()
        builder.appendLine("Patient Records")

        patients.forEachIndexed { index, patient ->
            builder.appendLine("Patient: $index")
            builder.appendLine("Total HEIFA Score: ${patient.totalHEIFAScore}/100")
            builder.appendLine("Discretionary: ${patient.discretionaryHEIFAScore}/10")
            builder.appendLine("Vegetables: ${patient.vegetablesHEIFAScore}/10")
            builder.appendLine("Fruit: ${patient.fruitHEIFAScore}/10")
            builder.appendLine("Grains & Cereals: ${patient.grainsAndCerealsHEIFAScore}/5")
            builder.appendLine("Whole Grains: ${patient.wholeGrainsHEIFAScore}/5")
            builder.appendLine("Meat & Alternatives: ${patient.meatAndAlternativesHEIFAScore}/10")
            builder.appendLine("Dairy & Alternatives: ${patient.dairyAndAlternativesHEIFAScore}/10")
            builder.appendLine("Sodium: ${patient.sodiumHEIFAScore}/10")
            builder.appendLine("Alcohol: ${patient.alcoholHEIFAScore}/5")
            builder.appendLine("Water: ${patient.waterHEIFAScore}/5")
            builder.appendLine("Sugar: ${patient.sugarHEIFAScore}/10")
            builder.appendLine("Saturated Fat: ${patient.saturatedFatHEIFAScore}/5")
            builder.appendLine("Unsaturated Fat: ${patient.unsaturatedFatHEIFAScore}/5")
        }

        return builder.toString()
    }



    suspend fun loadPatientData(patientID: Int) {
        val patient = patientRepository.getPatientByID(patientID)

        updatePatientID(patient.userID.toString())
        updatePatientName(patient.patientName)
        updatePhoneNumber(patient.patientPhoneNumber)
    }

    class SettingsViewModelFactory(context: Context) : ViewModelProvider.Factory {
        private val context = context.applicationContext
        override fun <T: ViewModel> create(modelClass: Class<T>): T =
            SettingsViewModel(context) as T
    }
}