package com.fit2081.assignment1kohkianwai34154965.data.nutricoach

import android.content.Context
import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.fit2081.assignment1kohkianwai34154965.BuildConfig
import com.fit2081.assignment1kohkianwai34154965.data.network.UiState
import com.fit2081.assignment1kohkianwai34154965.data.foodIntakes.FoodIntake
import com.fit2081.assignment1kohkianwai34154965.data.foodIntakes.FoodIntakeRepository
import com.fit2081.assignment1kohkianwai34154965.data.network.ResponseModel
import com.fit2081.assignment1kohkianwai34154965.data.patients.Patient
import com.fit2081.assignment1kohkianwai34154965.data.patients.PatientsRepository
import com.google.ai.client.generativeai.GenerativeModel
import com.google.ai.client.generativeai.type.content
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class NutriCoachViewModel(context: Context, patientID: String): ViewModel(){

    private val repository = NutriCoachTipsRepository(context = context)
    private val patientsRepository = PatientsRepository(context = context)
    private val foodIntakeRepository = FoodIntakeRepository(context = context)
    private val fruitsRepository: FruitsRepository = FruitsRepository()

    private val _allTips = MutableStateFlow<List<NutriCoachTips>>(emptyList())

    val allTips: StateFlow<List<NutriCoachTips>>
        get() = _allTips.asStateFlow()

    private val _fruitInput = MutableStateFlow("")
    val fruitInput: StateFlow<String> = _fruitInput.asStateFlow()

    private val _fruitInfo = MutableStateFlow<ResponseModel?>(null)
    val fruitInfo: StateFlow<ResponseModel?> = _fruitInfo.asStateFlow()

    private val _patient = MutableStateFlow<Patient?>(null)
    val patient: StateFlow<Patient?> = _patient.asStateFlow()

    private val _foodIntake = MutableStateFlow<FoodIntake?>(null)
    val foodIntake: StateFlow<FoodIntake?> = _foodIntake.asStateFlow()

    private val _fruitServeSize = MutableStateFlow(0.00)
    val fruitServeSize: StateFlow<Double> = _fruitServeSize.asStateFlow()

    private val _fruitVariationScore = MutableStateFlow(0.00)
    val fruitVariationScore: StateFlow<Double> = _fruitVariationScore.asStateFlow()

    private val _uiState: MutableStateFlow<UiState> =
        MutableStateFlow(UiState.Initial)

    val uiState: StateFlow<UiState> = _uiState.asStateFlow()

    private val _prompt: MutableStateFlow<String> = MutableStateFlow(
            "Generate a short encouraging message to help someone improve their fruit intake.")
    val prompt: StateFlow<String> = _prompt.asStateFlow()

    private val _result: MutableStateFlow<String> = MutableStateFlow("")
    val result: StateFlow<String> = _result.asStateFlow()

    private val _isScoreOptimal = MutableStateFlow(false)
    val isScoreOptimal: StateFlow<Boolean> = _isScoreOptimal.asStateFlow()

    private val generativeModel = GenerativeModel(
        modelName = "gemini-1.5-flash",
        apiKey = BuildConfig.apiKey
    )

    private val _showDialog: MutableStateFlow<Boolean> = MutableStateFlow(false)
    val showDialog: StateFlow<Boolean> = _showDialog.asStateFlow()

    init{
        refreshTips()
        loadPatient(patientID.toInt())
        updateFruitServeSize(patientID.toInt())
        updateFruitVariationScore(patientID.toInt())
    }

    fun updateFruitInput(input: String) {
        _fruitInput.value = input
    }

    fun getFruitInfo() {
        viewModelScope.launch {
            val result = fruitsRepository.getFruitInfo(_fruitInput.value)
            _fruitInfo.value = result
        }
    }

    fun loadPatient(patientID: Int) = viewModelScope.launch{
        _patient.value = patientsRepository.getPatientByID(patientID)
    }

    fun loadFoodIntake(patientID: Int) = viewModelScope.launch {
        _foodIntake.value = foodIntakeRepository.getFoodIntakeByPatientId(patientID)
    }

    fun updateShowDialog(value: Boolean){
        _showDialog.value = value
    }

    fun refreshTips() = viewModelScope.launch {
        try {
            repository.getAllTips().collect { tips ->
                _allTips.value = tips
            }
        } catch (e: Exception) {
            Log.e("GenAIViewModel", "Failed to collect tips", e)
            _allTips.value = emptyList()
        }
    }

    fun insertTips(nutriCoachTips: NutriCoachTips) = viewModelScope.launch {
        repository.insertTips(nutriCoachTips)
    }

    fun getTipsByID(patientID: Int): Flow<List<NutriCoachTips>> =
        repository.getTipsByID(patientID)

    fun deleteAllTips() = viewModelScope.launch{
        repository.deleteAllTips()
        refreshTips()
    }

    fun updateResult(result: String){
        _result.value = result
    }

    fun updateFruitServeSize(patientID: Int) = viewModelScope.launch{
        val patient = patientsRepository.getPatientByID(patientID)
        _fruitServeSize.value = patient.fruitServeSize
        isScoreOptimal()
    }

    fun updateFruitVariationScore(patientID: Int) = viewModelScope.launch{
        val patient = patientsRepository.getPatientByID(patientID)
        _fruitVariationScore.value = patient.fruitVariationsScore
        isScoreOptimal()
    }
    
    fun isScoreOptimal(){
        if(fruitServeSize.value < 2 || fruitVariationScore.value < 5){
            _isScoreOptimal.value = false
        }
        else {
            _isScoreOptimal.value = true
        }
    }

    fun sendPromptWithData(
        prompt: String,
        patientData: Patient,
        foodIntakeData: FoodIntake
    ) {
        _uiState.value = UiState.Loading

        val dataPrompt = buildString {
            appendLine(prompt)
            appendLine("\nPatient HEIFA Scores:\n")
            appendLine("Total HEIFA Score: ${patientData.totalHEIFAScore}/100")
            appendLine("Discretionary: ${patientData.discretionaryHEIFAScore}/10")
            appendLine("Vegetables: ${patientData.vegetablesHEIFAScore}/10")
            appendLine("Fruit: ${patientData.fruitHEIFAScore}/10")
            appendLine("Grains & Cereals: ${patientData.grainsAndCerealsHEIFAScore}/5")
            appendLine("Whole Grains: ${patientData.wholeGrainsHEIFAScore}/5")
            appendLine("Meat & Alternatives: ${patientData.meatAndAlternativesHEIFAScore}/10")
            appendLine("Dairy & Alternatives: ${patientData.dairyAndAlternativesHEIFAScore}/10")
            appendLine("Sodium: ${patientData.sodiumHEIFAScore}/10")
            appendLine("Alcohol: ${patientData.alcoholHEIFAScore}/5")
            appendLine("Water: ${patientData.waterHEIFAScore}/5")
            appendLine("Sugar: ${patientData.sugarHEIFAScore}/10")
            appendLine("Saturated Fat: ${patientData.saturatedFatHEIFAScore}/5")
            appendLine("Unsaturated Fat: ${patientData.unsaturatedFatHEIFAScore}/5")

            appendLine("\nFood Intake Questionnaire:\n (true = intake)")
            appendLine("Fruits: ${foodIntakeData.fruits}")
            appendLine("Vegetables: ${foodIntakeData.vegetables}")
            appendLine("Grains: ${foodIntakeData.grains}")
            appendLine("Red Meat: ${foodIntakeData.redMeat}")
            appendLine("Seafood: ${foodIntakeData.seafood}")
            appendLine("Poultry: ${foodIntakeData.poultry}")
            appendLine("Fish: ${foodIntakeData.fish}")
            appendLine("Eggs: ${foodIntakeData.eggs}")
            appendLine("Nuts or Seeds: ${foodIntakeData.nutsOrSeeds}")
            appendLine("Persona: ${foodIntakeData.persona}")
            appendLine("Meal Time: ${foodIntakeData.mealTime}")
            appendLine("Sleep Time: ${foodIntakeData.sleepTime}")
            appendLine("Wake Time: ${foodIntakeData.wakeTime}")
            appendLine("generate 200 words of advice")
        }

        viewModelScope.launch(Dispatchers.IO) {
            try {
                val response = generativeModel.generateContent(
                    content {
                        text(dataPrompt)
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


    class GenAIViewModelFactory(context: Context, patientID: String): ViewModelProvider.Factory{
        private val context = context.applicationContext
        private val patientID = patientID
        override fun <T: ViewModel> create(modelClass: Class<T>): T =
            NutriCoachViewModel(context, patientID) as T
    }
}