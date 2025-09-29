package com.fit2081.assignment1kohkianwai34154965

import android.app.Activity
import android.app.TimePickerDialog
import android.content.Context
import android.content.Intent
import android.icu.util.Calendar
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.Checkbox
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberTopAppBarState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.material3.AlertDialog
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModelProvider
import com.fit2081.assignment1kohkianwai34154965.data.AuthManager
import com.fit2081.assignment1kohkianwai34154965.data.foodIntakes.FoodIntake
import com.fit2081.assignment1kohkianwai34154965.data.foodIntakes.FoodIntakeViewModel
import com.fit2081.assignment1kohkianwai34154965.data.patients.PatientsViewModel
import com.fit2081.assignment1kohkianwai34154965.ui.theme.Assignment1KohKianWai34154965Theme
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class QuestionnaireActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val patientID = AuthManager.getPatientID()
            val foodIntakeViewModel: FoodIntakeViewModel = ViewModelProvider(
                this, FoodIntakeViewModel.FoodIntakeViewModelFactory(this@QuestionnaireActivity, patientID.toString())
            )[FoodIntakeViewModel::class.java]
            Assignment1KohKianWai34154965Theme {
                if (patientID != null) {
                    Questionnaire(foodIntakeViewModel, patientID.toInt())
                }
                }
            }
        }
    }


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Questionnaire(foodIntakeViewModel: FoodIntakeViewModel, patientID: Int) {

    val context = LocalContext.current
    val scrollBehavior = TopAppBarDefaults.enterAlwaysScrollBehavior(rememberTopAppBarState())

    val loadedFruits by foodIntakeViewModel.loadedFruits.collectAsState()
    val loadedVegetables by foodIntakeViewModel.loadedVegetables.collectAsState()
    val loadedGrains by foodIntakeViewModel.loadedGrains.collectAsState()
    val loadedRedMeat by foodIntakeViewModel.loadedRedMeat.collectAsState()
    val loadedSeafood by foodIntakeViewModel.loadedSeafood.collectAsState()
    val loadedPoultry by foodIntakeViewModel.loadedPoultry.collectAsState()
    val loadedFish by foodIntakeViewModel.loadedFish.collectAsState()
    val loadedEggs by foodIntakeViewModel.loadedEggs.collectAsState()
    val loadedNutsOrSeeds by foodIntakeViewModel.loadedNutsOrSeeds.collectAsState()

    val selectedPersona by foodIntakeViewModel.loadedPersona.collectAsState()
    val selectedTimeMeal by foodIntakeViewModel.loadedMealTime.collectAsState()
    val selectedTimeSleep by foodIntakeViewModel.loadedSleepTime.collectAsState()
    val selectedTimeWake by foodIntakeViewModel.loadedWakeTime.collectAsState()



    val foodCategories = listOf(
        "Fruits", "Vegetables", "Grains",
        "Red Meat", "Seafood", "Poultry",
        "Fish", "Eggs", "Nuts/Seeds"
    )

    val foodCheckedStates = listOf(
            loadedFruits, loadedVegetables, loadedGrains, loadedRedMeat, loadedSeafood,
            loadedPoultry, loadedFish, loadedEggs, loadedNutsOrSeeds
        )


    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    titleContentColor = MaterialTheme.colorScheme.primary
                ),
                // Title displayed in the center of the app bar
                title = {
                    Text(
                        "Food Intake Questionnaire",
                        fontWeight = FontWeight.Bold,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                },
                // Back button to navigate to the login screen
                navigationIcon = {
                    IconButton(onClick = {
                        AuthManager.logout()
                        context.startActivity(Intent(context, LoginScreenActivity::class.java))
                    }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back button description"
                        )
                    }
                },
                scrollBehavior = scrollBehavior
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Tick all the food categories you can eat",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .align(Alignment.Start) // Force alignment to the start
                    .padding(start = 16.dp)
            )

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp),
                horizontalAlignment = Alignment.Start
            ) {
                // Checkbox area
                LazyVerticalGrid(
                    // Set the number of column of the grid to 3
                    columns = GridCells.Fixed(3),
                    modifier = Modifier
                        .fillMaxWidth(),
                    // Space between vertical row
                    verticalArrangement = Arrangement.spacedBy(2.dp),
                    // Space between horizontal column
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    items(foodCategories.size) { index ->
                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Checkbox(
                                checked = foodCheckedStates[index],
                                onCheckedChange = { newCheckedState ->
                                    // Update the corresponding state when the checkbox is changed
                                    when (index) {
                                        0 -> foodIntakeViewModel.updateFruits(newCheckedState)
                                        1 -> foodIntakeViewModel.updateVegetables(newCheckedState)
                                        2 -> foodIntakeViewModel.updateGrains(newCheckedState)
                                        3 -> foodIntakeViewModel.updateRedMeat(newCheckedState)
                                        4 -> foodIntakeViewModel.updateSeafood(newCheckedState)
                                        5 -> foodIntakeViewModel.updatePoultry(newCheckedState)
                                        6 -> foodIntakeViewModel.updateFish(newCheckedState)
                                        7 -> foodIntakeViewModel.updateEggs(newCheckedState)
                                        8 -> foodIntakeViewModel.updateNutsOrSeeds(newCheckedState)
                                    }
                                }
                            )
                            Text(
                                text = foodCategories[index],
                                fontSize = 14.sp
                            )
                        }
                    }
                }

                Spacer(Modifier.height(8.dp))

                Text(
                    text = "Your Persona",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(horizontal = 8.dp)
                )

                Text(
                    text = "People can be broadly classified into 6 different types " +
                            "based on their eating preferences. " +
                            "Click on each button below to find out the different types, " +
                            "and select the type that best fits you!",
                    fontSize = 12.sp,
                    modifier = Modifier.padding(horizontal = 8.dp)
                )

                // modal dialog state
                val showHealthDevoteeDialog by foodIntakeViewModel.showHealthDevoteeDialog.collectAsState()
                val showMindfulEaterDialog by foodIntakeViewModel.showMindfulEaterDialog.collectAsState()
                val showWellnessStriverDialog by foodIntakeViewModel.showWellnessStriverDialog.collectAsState()
                val showBalanceSeekerDialog by foodIntakeViewModel.showBalanceSeekerDialog.collectAsState()
                val showHealthProcrastinatorDialog by foodIntakeViewModel.showHealthProcrastinatorDialog.collectAsState()
                val showFoodCarefreeDialog by foodIntakeViewModel.showFoodCarefreeDialog.collectAsState()

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 8.dp),
                    // Add space between buttons
                    horizontalArrangement = Arrangement.spacedBy(20.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Button(
                        onClick = {
                            foodIntakeViewModel.updateShowHealthDevoteeDialog(true)
                        },
                        modifier = Modifier
                            .height(36.dp)
                            .wrapContentWidth(),
                        shape = RoundedCornerShape(4.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFF802BE8)
                        ),
                        // Remove extra leading/trailing space inside the button
                        contentPadding = PaddingValues(horizontal = 8.dp)
                    ) {
                        Text("Health Devotee")
                    }
                    if (showHealthDevoteeDialog) {
                        AlertDialog(
                            onDismissRequest = {
                                foodIntakeViewModel.updateShowHealthDevoteeDialog(false)
                            },
                            confirmButton = {},
                            icon = {
                                Image(
                                    painter = painterResource(id = R.drawable.persona_1),
                                    contentDescription = "Health devotee image",
                                    modifier = Modifier.size(160.dp)
                                )
                            },
                            title = { Text(
                                text = "Health Devotee",
                                fontWeight = FontWeight.Bold,
                                fontSize = 20.sp
                                    ) },
                            text = {
                                Text("I’m passionate about healthy eating & health " +
                                        "plays a big part in my life. I use social media to " +
                                        "follow active lifestyle personalities or get " +
                                        "new recipes/exercise ideas. I may even buy superfoods " +
                                        "or follow a particular type of diet. I like to " +
                                        "think I am super healthy.",
                                    textAlign = TextAlign.Center)
                            },
                            dismissButton = {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth(),
                                    horizontalArrangement = Arrangement.Center
                                ){
                                    Button(
                                        onClick = {
                                            foodIntakeViewModel.updateShowHealthDevoteeDialog(false)
                                        },
                                        shape = RoundedCornerShape(4.dp),
                                        colors = ButtonDefaults.buttonColors(
                                            containerColor = Color(0xFF802BE8)
                                        )
                                    ) {
                                        Text("Dismiss")
                                    }
                                }
                            }
                        )
                    }

                    Button(
                        onClick = {
                            foodIntakeViewModel.updateShowMindfulEaterDialog(true)
                        },
                        modifier = Modifier
                            .height(36.dp)
                            .wrapContentWidth(),
                        shape = RoundedCornerShape(4.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFF802BE8)
                        ),
                        contentPadding = PaddingValues(horizontal = 8.dp)
                    ) {
                        Text("Mindful Eater")
                    }
                    if (showMindfulEaterDialog) {
                        AlertDialog(
                            onDismissRequest = {
                                foodIntakeViewModel.updateShowMindfulEaterDialog(false)
                            },
                            confirmButton = {},
                            icon = {
                                Image(
                                    painter = painterResource(id = R.drawable.persona_2),
                                    contentDescription = "Mindful eater image",
                                    modifier = Modifier.size(160.dp)
                                )
                            },
                            title = { Text(
                                text = "Mindful Eater",
                                fontWeight = FontWeight.Bold,
                                fontSize = 20.sp
                            ) },
                            text = {
                                Text("I’m health-conscious and being healthy and " +
                                        "eating healthy is important to me. Although health " +
                                        "means different things to different people, " +
                                        "I make conscious lifestyle decisions about eating " +
                                        "based on what I believe healthy means. I look for " +
                                        "new recipes and healthy eating information " +
                                        "on social media.",
                                    textAlign = TextAlign.Center)
                            },
                            dismissButton = {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth(),
                                    horizontalArrangement = Arrangement.Center
                                ){
                                    Button(
                                        onClick = {
                                            foodIntakeViewModel.updateShowMindfulEaterDialog(false)
                                        },
                                        shape = RoundedCornerShape(4.dp),
                                        colors = ButtonDefaults.buttonColors(
                                            containerColor = Color(0xFF802BE8)
                                        )
                                    ) {
                                        Text("Dismiss")
                                    }
                                }
                            }
                        )
                    }

                    Button(
                        onClick = {
                            foodIntakeViewModel.updateShowWellnessStriverDialog(true)
                        },
                        modifier = Modifier
                            .height(36.dp)
                            .wrapContentWidth(),
                        shape = RoundedCornerShape(4.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFF802BE8)
                        ),
                        contentPadding = PaddingValues(horizontal = 8.dp)
                    ) {
                        Text("Wellness Striver", fontSize = 14.sp)
                    }
                    if (showWellnessStriverDialog) {
                        AlertDialog(
                            onDismissRequest = {
                                foodIntakeViewModel.updateShowWellnessStriverDialog(false)
                            },
                            confirmButton = {},
                            icon = {
                                Image(
                                    painter = painterResource(id = R.drawable.persona_3),
                                    contentDescription = "Wellness striver image",
                                    modifier = Modifier.size(160.dp)
                                )
                            },
                            title = { Text(
                                text = "Wellness Striver",
                                fontWeight = FontWeight.Bold,
                                fontSize = 20.sp
                            ) },
                            text = {
                                Text("I aspire to be healthy (but struggle sometimes). " +
                                        "Healthy eating is hard work! I’ve tried to improve " +
                                        "my diet, but always find things that make it difficult " +
                                        "to stick with the changes. Sometimes I notice recipe " +
                                        "ideas or healthy eating hacks, and if it seems " +
                                        "easy enough, I’ll give it a go.",
                                    textAlign = TextAlign.Center)
                            },
                            dismissButton = {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth(),
                                    horizontalArrangement = Arrangement.Center
                                ){
                                    Button(
                                        onClick = {
                                            foodIntakeViewModel.updateShowWellnessStriverDialog(false)
                                        },
                                        shape = RoundedCornerShape(4.dp),
                                        colors = ButtonDefaults.buttonColors(
                                            containerColor = Color(0xFF802BE8)
                                        )
                                    ) {
                                        Text("Dismiss")
                                    }
                                }
                            }
                        )
                    }
                }

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 8.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Button(
                        onClick = {
                            foodIntakeViewModel.updateShowBalanceSeekerDialog(true)
                        },
                        modifier = Modifier
                            .height(36.dp)
                            .wrapContentWidth(),
                        shape = RoundedCornerShape(4.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFF802BE8)
                        ),
                        // Remove extra leading/trailing space inside the button
                        contentPadding = PaddingValues(horizontal = 8.dp)
                    ) {
                        Text("Balance Seeker")
                    }
                    if (showBalanceSeekerDialog) {
                        AlertDialog(
                            onDismissRequest = {
                                foodIntakeViewModel.updateShowBalanceSeekerDialog(false)
                            },
                            confirmButton = {},
                            icon = {
                                Image(
                                    painter = painterResource(id = R.drawable.persona_4),
                                    contentDescription = "Balance seeker image",
                                    modifier = Modifier.size(160.dp)
                                )
                            },
                            title = { Text(
                                text = "Balance Seeker",
                                fontWeight = FontWeight.Bold,
                                fontSize = 20.sp
                            ) },
                            text = {
                                Text("I try and live a balanced lifestyle, " +
                                        "and I think that all foods are okay in moderation. " +
                                        "I shouldn’t have to feel guilty about eating a piece " +
                                        "of cake now and again. I get all sorts of inspiration " +
                                        "from social media like finding out about new " +
                                        "restaurants, fun recipes and sometimes " +
                                        "healthy eating tips.",
                                    textAlign = TextAlign.Center)
                            },
                            dismissButton = {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth(),
                                    horizontalArrangement = Arrangement.Center
                                ){
                                    Button(
                                        onClick = {
                                            foodIntakeViewModel.updateShowBalanceSeekerDialog(false)
                                        },
                                        shape = RoundedCornerShape(4.dp),
                                        colors = ButtonDefaults.buttonColors(
                                            containerColor = Color(0xFF802BE8)
                                        )
                                    ) {
                                        Text("Dismiss")
                                    }
                                }
                            }
                        )
                    }

                    Button(
                        onClick = {
                            foodIntakeViewModel.updateShowHealthProcrastinatorDialog(true)
                        },
                        modifier = Modifier
                            .height(36.dp)
                            .wrapContentWidth(),
                        shape = RoundedCornerShape(4.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFF802BE8)
                        ),
                        contentPadding = PaddingValues(horizontal = 8.dp)
                    ) {
                        Text("Health Procrastinator")
                    }
                    if (showHealthProcrastinatorDialog) {
                        AlertDialog(
                            onDismissRequest = {
                                foodIntakeViewModel.updateShowHealthProcrastinatorDialog(false)
                            },
                            confirmButton = {},
                            icon = {
                                Image(
                                    painter = painterResource(id = R.drawable.persona_5),
                                    contentDescription = "Health procrastinator image",
                                    modifier = Modifier.size(160.dp)
                                )
                            },
                            title = { Text(
                                text = "Health Procrastinator",
                                fontWeight = FontWeight.Bold,
                                fontSize = 20.sp
                            ) },
                            text = {
                                Text("I’m contemplating healthy eating but it’s not a " +
                                        "priority for me right now. I know the basics about " +
                                        "what it means to be healthy, but it doesn’t " +
                                        "seem relevant to me right now. I have taken a few " +
                                        "steps to be healthier but I am not motivated to make " +
                                        "it a high priority because I have too many other " +
                                        "things going on in my life.",
                                    textAlign = TextAlign.Center)
                            },
                            dismissButton = {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth(),
                                    horizontalArrangement = Arrangement.Center
                                ){
                                    Button(
                                        onClick = {
                                            foodIntakeViewModel.updateShowHealthProcrastinatorDialog(false)
                                        },
                                        shape = RoundedCornerShape(4.dp),
                                        colors = ButtonDefaults.buttonColors(
                                            containerColor = Color(0xFF802BE8)
                                        )
                                    ) {
                                        Text("Dismiss")
                                    }
                                }
                            }
                        )
                    }

                    Button(
                        onClick = {
                            foodIntakeViewModel.updateShowFoodCarefreeDialog(true)
                        },
                        modifier = Modifier
                            .height(36.dp)
                            .wrapContentWidth(),
                        shape = RoundedCornerShape(4.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFF802BE8)
                        ),
                        contentPadding = PaddingValues(horizontal = 8.dp)
                    ) {
                        Text("Food Carefree", fontSize = 14.sp)
                    }
                    if (showFoodCarefreeDialog) {
                        AlertDialog(
                            onDismissRequest = {
                                foodIntakeViewModel.updateShowFoodCarefreeDialog(false)
                            },
                            confirmButton = {},
                            icon = {
                                Image(
                                    painter = painterResource(id = R.drawable.persona_6),
                                    contentDescription = "Food carefree image",
                                    modifier = Modifier.size(160.dp)
                                )
                            },
                            title = { Text(
                                text = "Food Carefree",
                                fontWeight = FontWeight.Bold,
                                fontSize = 20.sp
                            ) },
                            text = {
                                Text("I’m not bothered about healthy eating. " +
                                        "I don’t really see the point and I don’t think " +
                                        "about it. I don’t really notice healthy eating tips " +
                                        "or recipes and I don’t care what I eat.",
                                    textAlign = TextAlign.Center)
                            },
                            dismissButton = {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth(),
                                    horizontalArrangement = Arrangement.Center
                                ){
                                    Button(
                                        onClick = {
                                            foodIntakeViewModel.updateShowFoodCarefreeDialog(false)
                                        },
                                        shape = RoundedCornerShape(4.dp),
                                        colors = ButtonDefaults.buttonColors(
                                            containerColor = Color(0xFF802BE8)
                                        )
                                    ) {
                                        Text("Dismiss")
                                    }
                                }
                            }
                        )
                    }
                }

                Spacer(Modifier.height(30.dp))
                HorizontalDivider(thickness = 1.dp, color = Color.LightGray)

                Text(
                    text = "Which persona best fits you?",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier
                        .padding(top = 4.dp)
                        .padding(horizontal = 10.dp)
                )
            }

            var expanded by remember { mutableStateOf(false) }
            val personaOptions = listOf(
                "Health Devotee",
                "Mindful Eater",
                "Wellness Striver",
                "Balance Seeker",
                "Health Procrastinator",
                "Food Carefree"
            )

            ExposedDropdownMenuBox(
                expanded = expanded,
                onExpandedChange = {
                    expanded = !expanded
                },
                modifier = Modifier.padding(horizontal = 16.dp)
            ) {
                OutlinedTextField(
                    value = selectedPersona,
                    onValueChange = { },
                    // Makes the text field non-editable
                    readOnly = true,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp)
                        .menuAnchor(),
                    shape = RoundedCornerShape(16.dp),
                    trailingIcon = {
                        Icon(
                            imageVector = Icons.Filled.KeyboardArrowDown,
                            contentDescription = null
                        )
                    }
                )

                ExposedDropdownMenu(
                    expanded = expanded,
                    onDismissRequest = { expanded = false },
                ) {
                    personaOptions.forEach { option ->
                        DropdownMenuItem(
                            text = { Text(option) },
                            onClick = {
                                foodIntakeViewModel.updatePersona(option)
                                expanded = false
                            },
                            modifier = Modifier.height(28.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(40.dp))

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp), // Add padding for consistent spacing
                horizontalAlignment = Alignment.Start // Align content to the start (left)
            ) {
                Text(
                    text = "Timings",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier

                )

                val mealTimePickerDialog = TimePickerFun(
                    mTime = selectedTimeMeal,
                    selectedTime = { newTime -> foodIntakeViewModel.updateMealTime(newTime) })
                val sleepTimePickerDialog = TimePickerFun(
                    mTime = selectedTimeSleep,
                    selectedTime = { newTime -> foodIntakeViewModel.updateSleepTime(newTime) })
                val wakeTimePickerDialog = TimePickerFun(
                    mTime = selectedTimeWake,
                    selectedTime = { newTime -> foodIntakeViewModel.updateWakeTime(newTime) })

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .fillMaxWidth()
                ) {
                    Text(
                        text = "What time of day approx. do you normally eat your biggest meal?",
                        fontSize = 14.sp,
                        modifier = Modifier.width(230.dp)
                    )

                    Spacer(modifier = Modifier.width(10.dp))

                    Button(
                        onClick = { mealTimePickerDialog.show() },
                        modifier = Modifier
                            .height(34.dp)
                            .border(1.dp, Color.Gray, RoundedCornerShape(8.dp)),
                        shape = RoundedCornerShape(8.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color.White)
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.clock_icon),
                            contentDescription = "Select Time",
                            modifier = Modifier.padding(end = 8.dp)
                        )
                        Text(
                            text = selectedTimeMeal,
                            color = Color.Gray,
                            fontSize = 16.sp)
                    }

                }

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 8.dp)
                ) {
                    Text(
                        text = "What time of day approx. do you go to sleep at night?",
                        fontSize = 14.sp,
                        modifier = Modifier.width(230.dp)
                    )

                    Spacer(modifier = Modifier.width(10.dp))

                    Button(
                        onClick = { sleepTimePickerDialog.show() },
                        modifier = Modifier
                            .height(34.dp)
                            .border(1.dp, Color.Gray, RoundedCornerShape(8.dp)),
                        shape = RoundedCornerShape(8.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color.White)
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.clock_icon),
                            contentDescription = "Select Time",
                            modifier = Modifier.padding(end = 8.dp)
                        )
                        Text(
                            text = selectedTimeSleep,
                            color = Color.Gray,
                            fontSize = 16.sp)
                    }

                }

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 8.dp)
                ) {
                    Text(
                        text = "What time of day approx. do you wake up in the morning?",
                        fontSize = 14.sp,
                        modifier = Modifier.width(230.dp)
                    )

                    Spacer(modifier = Modifier.width(10.dp))

                    Button(
                        onClick = { wakeTimePickerDialog.show() },
                        modifier = Modifier
                            .height(34.dp)
                            .border(1.dp, Color.Gray, RoundedCornerShape(8.dp)),
                        shape = RoundedCornerShape(8.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color.White)
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.clock_icon),
                            contentDescription = "Select Time",
                            modifier = Modifier.padding(end = 8.dp)
                        )
                        Text(
                            text = selectedTimeWake,
                            color = Color.Gray,
                            fontSize = 16.sp)
                    }

                }
            }

            // Save button
            Button(
                onClick = {
                    val isValid = foodIntakeViewModel.validateQuestionnaireInputs()
                    if(isValid){
                        CoroutineScope(Dispatchers.IO).launch {
                            val aPatientFoodIntake = foodIntakeViewModel.getFoodIntakeByPatientID(patientID)
                            val foodIntake = aPatientFoodIntake.copy(
                                patientId = patientID,
                                fruits = foodCheckedStates[0],
                                vegetables = foodCheckedStates[1],
                                grains = foodCheckedStates[2],
                                redMeat = foodCheckedStates[3],
                                seafood = foodCheckedStates[4],
                                poultry = foodCheckedStates[5],
                                fish = foodCheckedStates[6],
                                eggs = foodCheckedStates[7],
                                nutsOrSeeds = foodCheckedStates[8],
                                persona = selectedPersona,
                                mealTime = selectedTimeMeal,
                                sleepTime = selectedTimeSleep,
                                wakeTime = selectedTimeWake
                            )
                            // Save the food intake data to the database
                            foodIntakeViewModel.update(foodIntake)
                            foodIntakeViewModel.setHasCompletedQuestionnaireToTrue(patientID)
                        }

                        Toast.makeText(context, "Inputs valid", Toast.LENGTH_LONG).show()
                        val intent = Intent(context, HomeScreenActivity::class.java)
                        context.startActivity(intent)

                    } else {
                        Toast.makeText(context, "Invalid Input (Please select correct input)", Toast.LENGTH_LONG).show()
                    }
                    },

                modifier = Modifier.padding(top = 16.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF802BE8)
                )
            ) {
                Text("Save")
            }
        }
    }
}


@Composable
fun TimePickerFun(mTime: String, selectedTime: (String) -> Unit): TimePickerDialog {
    val mContext = LocalContext.current
    // Get the calendar instance
    val mCalendar = Calendar.getInstance()

    // Get the current hour and minutes
    val currentHour = mCalendar.get(Calendar.HOUR_OF_DAY)
    val currentMinute = mCalendar.get(Calendar.MINUTE)

    // Set the calendar's time to the current time
    mCalendar.time = Calendar.getInstance().time

    return TimePickerDialog(
        mContext,
        { _, currentHour: Int, currentMinute: Int ->
            val formattedDate = "%02d:%02d".format(currentHour, currentMinute)
            selectedTime(formattedDate)
        }, currentHour, currentMinute, false
    )
}

