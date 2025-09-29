package com.fit2081.assignment1kohkianwai34154965.data.foodIntakes

import android.content.Context
import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.fit2081.assignment1kohkianwai34154965.data.patients.Patient
import com.fit2081.assignment1kohkianwai34154965.data.patients.PatientsRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.forEach
import kotlinx.coroutines.launch
import java.io.BufferedReader
import java.io.InputStreamReader

class FoodIntakeViewModel(context: Context, patientID: String) : ViewModel() {

    private val foodIntakeRepository: FoodIntakeRepository = FoodIntakeRepository(context)
    private val patientsRepository: PatientsRepository = PatientsRepository(context)

    val allFoodIntake: Flow<List<FoodIntake>> = foodIntakeRepository.allFoodIntake

    private val _loadedFruits = MutableStateFlow(false)
    val loadedFruits: StateFlow<Boolean> = _loadedFruits.asStateFlow()

    private val _loadedVegetables = MutableStateFlow(false)
    val loadedVegetables: StateFlow<Boolean> = _loadedVegetables.asStateFlow()

    private val _loadedGrains = MutableStateFlow(false)
    val loadedGrains: StateFlow<Boolean> = _loadedGrains.asStateFlow()

    private val _loadedRedMeat = MutableStateFlow(false)
    val loadedRedMeat: StateFlow<Boolean> = _loadedRedMeat.asStateFlow()

    private val _loadedSeafood = MutableStateFlow(false)
    val loadedSeafood: StateFlow<Boolean> = _loadedSeafood.asStateFlow()

    private val _loadedPoultry = MutableStateFlow(false)
    val loadedPoultry: StateFlow<Boolean> = _loadedPoultry.asStateFlow()

    private val _loadedFish = MutableStateFlow(false)
    val loadedFish: StateFlow<Boolean> = _loadedFish.asStateFlow()

    private val _loadedEggs = MutableStateFlow(false)
    val loadedEggs: StateFlow<Boolean> = _loadedEggs.asStateFlow()

    private val _loadedNutsOrSeeds = MutableStateFlow(false)
    val loadedNutsOrSeeds: StateFlow<Boolean> = _loadedNutsOrSeeds.asStateFlow()

    private val _loadedPersona = MutableStateFlow("")
    val loadedPersona: StateFlow<String> = _loadedPersona.asStateFlow()

    private val _loadedMealTime = MutableStateFlow("00:00")
    val loadedMealTime: StateFlow<String> = _loadedMealTime.asStateFlow()

    private val _loadedSleepTime = MutableStateFlow("00:00")
    val loadedSleepTime: StateFlow<String> = _loadedSleepTime.asStateFlow()

    private val _loadedWakeTime = MutableStateFlow("00:00")
    val loadedWakeTime: StateFlow<String> = _loadedWakeTime.asStateFlow()

    private val _showHealthDevoteeDialog = MutableStateFlow(false)
    val showHealthDevoteeDialog: StateFlow<Boolean> = _showHealthDevoteeDialog.asStateFlow()

    private val _showMindfulEaterDialog = MutableStateFlow(false)
    val showMindfulEaterDialog: StateFlow<Boolean> = _showMindfulEaterDialog.asStateFlow()

    private val _showWellnessStriverDialog = MutableStateFlow(false)
    val showWellnessStriverDialog: StateFlow<Boolean> = _showWellnessStriverDialog.asStateFlow()

    private val _showBalanceSeekerDialog = MutableStateFlow(false)
    val showBalanceSeekerDialog: StateFlow<Boolean> = _showBalanceSeekerDialog.asStateFlow()

    private val _showHealthProcrastinatorDialog = MutableStateFlow(false)
    val showHealthProcrastinatorDialog: StateFlow<Boolean> = _showHealthProcrastinatorDialog.asStateFlow()

    private val _showFoodCarefreeDialog = MutableStateFlow(false)
    val showFoodCarefreeDialog: StateFlow<Boolean> = _showFoodCarefreeDialog.asStateFlow()

    init {
        loadDefaultFoodIntakeData(context, "data.csv")
        loadFoodIntakeForPatient(patientID.toInt())
    }

    fun updateFruits(value: Boolean) {
        _loadedFruits.value = value
    }

    fun updateVegetables(value: Boolean) {
        _loadedVegetables.value = value
    }

    fun updateGrains(value: Boolean) {
        _loadedGrains.value = value
    }

    fun updateRedMeat(value: Boolean) {
        _loadedRedMeat.value = value
    }

    fun updateSeafood(value: Boolean) {
        _loadedSeafood.value = value
    }

    fun updatePoultry(value: Boolean) {
        _loadedPoultry.value = value
    }

    fun updateFish(value: Boolean) {
        _loadedFish.value = value
    }

    fun updateEggs(value: Boolean) {
        _loadedEggs.value = value
    }

    fun updateNutsOrSeeds(value: Boolean) {
        _loadedNutsOrSeeds.value = value
    }

    fun updatePersona(persona: String) {
        _loadedPersona.value = persona
    }

    fun updateMealTime(time: String) {
        _loadedMealTime.value = time
    }

    fun updateSleepTime(time: String) {
        _loadedSleepTime.value = time
    }

    fun updateWakeTime(time: String) {
        _loadedWakeTime.value = time
    }

    fun updateShowHealthDevoteeDialog(value: Boolean){
        _showHealthDevoteeDialog.value = value
    }

    fun updateShowMindfulEaterDialog(value: Boolean) {
        _showMindfulEaterDialog.value = value
    }

    fun updateShowWellnessStriverDialog(value: Boolean) {
        _showWellnessStriverDialog.value = value
    }

    fun updateShowBalanceSeekerDialog(value: Boolean) {
        _showBalanceSeekerDialog.value = value
    }

    fun updateShowHealthProcrastinatorDialog(value: Boolean) {
        _showHealthProcrastinatorDialog.value = value
    }

    fun updateShowFoodCarefreeDialog(value: Boolean) {
        _showFoodCarefreeDialog.value = value
    }

    fun insert(foodIntake: FoodIntake) = viewModelScope.launch {
        foodIntakeRepository.insert(foodIntake)
    }

    fun delete(foodIntake: FoodIntake) = viewModelScope.launch {
        foodIntakeRepository.delete(foodIntake)
    }

    fun update(foodIntake: FoodIntake) = viewModelScope.launch {
        foodIntakeRepository.update(foodIntake)
    }

    suspend fun getFoodIntakeByPatientID(patientID: Int): FoodIntake {
        return foodIntakeRepository.getFoodIntakeByPatientId(patientID)
    }

    fun deleteAllFoodIntake() = viewModelScope.launch {
        foodIntakeRepository.deleteAllFoodIntake()
    }

    fun setHasCompletedQuestionnaireToTrue(patientID: Int) = viewModelScope.launch{
        patientsRepository.setHasCompletedQuestionnaireToTrue(patientID)
    }

    fun validateInputTime(): Boolean{
        if (_loadedSleepTime.value < _loadedWakeTime.value) {
            if (_loadedMealTime.value >= _loadedSleepTime.value && _loadedMealTime.value < _loadedWakeTime.value) {
                return false
            }
        } else {
            if (_loadedMealTime.value >= _loadedSleepTime.value || _loadedMealTime.value < _loadedWakeTime.value) {
                return false
            }
        }
        if(_loadedMealTime.value == _loadedWakeTime.value ||
            _loadedMealTime.value == _loadedSleepTime.value ||
            _loadedWakeTime.value == _loadedSleepTime.value){
            return false
        }
        return true
    }

    fun validateQuestionnaireInputs(): Boolean {
        val isAnyFoodSelected = listOf(
            loadedFruits.value,
            loadedVegetables.value,
            loadedGrains.value,
            loadedRedMeat.value,
            loadedSeafood.value,
            loadedPoultry.value,
            loadedFish.value,
            loadedEggs.value,
            loadedNutsOrSeeds.value
        ).any { it }

        val isPersonaSelected = loadedPersona.value.isNotBlank()
        val isTimeValid = validateInputTime()

        return isAnyFoodSelected && isPersonaSelected && isTimeValid
    }

    fun loadDefaultFoodIntakeData(context: Context, fileName: String) {
        val sharedPref = context.getSharedPreferences("app_preference", Context.MODE_PRIVATE)
        val isFirstRun = sharedPref.getBoolean("is_first_load_food_intake", true)

        if(isFirstRun){
            // clear all the previous data
            deleteAllFoodIntake()
            viewModelScope.launch {
                val assets = context.assets
                try{
                    val inputStream = assets.open(fileName)
                    val reader = BufferedReader(InputStreamReader(inputStream))
                    reader.useLines { lines ->
                        lines.drop(1).forEach { line ->
                            val row = line.split(",")
                            val foodIntake = FoodIntake(patientId = row[1].trim().toInt())
                            insert(foodIntake)
                        }
                    }
                    sharedPref.edit().putBoolean("is_first_load_food_intake", false).apply()

                } catch (e: Exception) {
                    Log.e("CSVLoader", "An error occurred", e)
                }
            }
        }
    }

    fun loadFoodIntakeForPatient(patientID: Int) = viewModelScope.launch {
        val foodIntake = foodIntakeRepository.getFoodIntakeByPatientId(patientID)

        // Populate StateFlows if found
        updateFruits(foodIntake.fruits)
        updateVegetables(foodIntake.vegetables)
        updateGrains(foodIntake.grains)
        updateRedMeat(foodIntake.redMeat)
        updateSeafood(foodIntake.seafood)
        updatePoultry(foodIntake.poultry)
        updateFish(foodIntake.fish)
        updateEggs(foodIntake.eggs)
        updateNutsOrSeeds(foodIntake.nutsOrSeeds)
        updatePersona(foodIntake.persona)
        updateMealTime(foodIntake.mealTime)
        updateSleepTime(foodIntake.sleepTime)
        updateWakeTime(foodIntake.wakeTime)
    }

    class FoodIntakeViewModelFactory(context: Context, patientID: String) : ViewModelProvider.Factory {
        private val context = context.applicationContext
        private val patientID = patientID
        override fun <T: ViewModel> create(modelClass: Class<T>): T =
            FoodIntakeViewModel(context, patientID) as T
    }
}