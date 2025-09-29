package com.fit2081.assignment1kohkianwai34154965

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Face
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModelProvider
import coil.compose.AsyncImage
import com.fit2081.assignment1kohkianwai34154965.data.AuthManager
import com.fit2081.assignment1kohkianwai34154965.data.network.UiState
import com.fit2081.assignment1kohkianwai34154965.data.nutricoach.NutriCoachViewModel
import com.fit2081.assignment1kohkianwai34154965.data.nutricoach.NutriCoachTips
import com.fit2081.assignment1kohkianwai34154965.ui.theme.Assignment1KohKianWai34154965Theme

class NutriCoachScreenActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val userID = AuthManager.getPatientID()
            val nutriCoachViewModel: NutriCoachViewModel = ViewModelProvider(
                this, NutriCoachViewModel.GenAIViewModelFactory(this@NutriCoachScreenActivity, userID.toString())
            )[NutriCoachViewModel::class.java]
            Assignment1KohKianWai34154965Theme {
                if(userID != null){
                    NutriCoachScreen(nutriCoachViewModel, userID.toInt())
                }
            }
        }
    }
}

@Composable
fun NutriCoachScreen(nutriCoachViewModel: NutriCoachViewModel, userID: Int){

    var selectedTab by remember { mutableStateOf(2) }
    val context = LocalContext.current

    val fruitInput by nutriCoachViewModel.fruitInput.collectAsState()
    val prompt by nutriCoachViewModel.prompt.collectAsState()
    val result by nutriCoachViewModel.result.collectAsState()
    val uiState by nutriCoachViewModel.uiState.collectAsState()
    val showDialog by nutriCoachViewModel.showDialog.collectAsState()

    val foodIntake by nutriCoachViewModel.foodIntake.collectAsState()
    nutriCoachViewModel.loadFoodIntake(userID)

    val patient by nutriCoachViewModel.patient.collectAsState()
    nutriCoachViewModel.loadPatient(userID)


    Scaffold(
        floatingActionButton = {Button(
            onClick = {
                nutriCoachViewModel.updateShowDialog(true)
            },
            shape = RoundedCornerShape(8.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF802BE8)
            ),
        ) {
            Text("Show All Tips")
        }},
        bottomBar = {
            BottomAppBar(
                modifier = Modifier.height(80.dp),
                containerColor = Color.White,
            ) {
                NavigationBarItem(
                    icon = {
                        Icon(
                            imageVector = Icons.Default.Home,
                            contentDescription = "Home icon",
                        )
                    },
                    label = { Text("Home", color = Color.Gray) },
                    selected = selectedTab == 0,
                    onClick = {
                        selectedTab = 0
                        val intent = Intent(context, HomeScreenActivity::class.java)
                        context.startActivity(intent)
                    }
                )

                NavigationBarItem(
                    icon = {
                        Icon(
                            imageVector = Icons.Default.Info,
                            contentDescription = "Insight icon",
                        )
                    },
                    label = { Text("Insights", color = Color.Gray) },
                    selected = selectedTab == 1,
                    onClick = {
                        selectedTab = 1
                        val intent = Intent(context, InsightsScreenActivity::class.java)
                        context.startActivity(intent)
                    }
                )

                NavigationBarItem(
                    icon = {
                        Icon(
                            imageVector = Icons.Default.Face,
                            contentDescription = "NutriCoach icon",
                        )
                    },
                    label = { Text("NutriCoach", color = Color.Gray) },
                    selected = selectedTab == 2,
                    onClick = {
                        selectedTab = 2
                    }
                )

                NavigationBarItem(
                    icon = {
                        Icon(
                            imageVector = Icons.Default.Settings,
                            contentDescription = "Settings icon",
                        )
                    },
                    label = { Text("Settings", color = Color.Gray) },
                    selected = selectedTab == 3,
                    onClick = {
                        selectedTab = 3
                        val intent = Intent(context, SettingsScreenActivity::class.java)
                        context.startActivity(intent)
                    }
                )
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .padding(horizontal = 12.dp)
                .fillMaxSize(),
            horizontalAlignment = Alignment.Start
        ){
            Spacer(modifier = Modifier.height(24.dp))

            Text (text = "NutriCoach",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .fillMaxWidth()
                    .wrapContentWidth(Alignment.CenterHorizontally))

            Spacer(modifier = Modifier.height(20.dp))

            val isScoreOptimal by nutriCoachViewModel.isScoreOptimal.collectAsState()

            if(!isScoreOptimal){
                FruitInfoSection(fruitInput, nutriCoachViewModel)
            } else {
                AsyncImage(
                    model = "https://picsum.photos/400/300",
                    contentDescription = "Random image",
                    modifier = Modifier
                        .fillMaxWidth()
                )
            }


            Spacer(modifier = Modifier.height(8.dp))

            Button(
                onClick = {
                    patient?.let {
                        foodIntake?.let { it1 ->
                            nutriCoachViewModel.sendPromptWithData("Provide dietary advice based on the following data:" ,
                                it, it1
                            )
                        }
                    }
                },
                enabled = prompt.isNotEmpty(),
                shape = RoundedCornerShape(8.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF802BE8)
                ),
            ) {
                Icon(Icons.Default.Search, contentDescription = "Search icon")
                Spacer(modifier = Modifier.width(4.dp))
                Text("Motivation Message (AI)")
            }

            var textColor = MaterialTheme.colorScheme.onSurface
            if(uiState is UiState.Loading){
                CircularProgressIndicator(modifier = Modifier.align(Alignment.CenterHorizontally))
            } else {
                if(uiState is UiState.Error){
                    textColor = MaterialTheme.colorScheme.error
                    nutriCoachViewModel.updateResult((uiState as UiState.Error).errorMessage)
                }
                else if(uiState is UiState.Success){
                    textColor = MaterialTheme.colorScheme.onSurface
                    val genAIResult = (uiState as UiState.Success).outputString
                    nutriCoachViewModel.updateResult(genAIResult)

                    // Add the result in table if the result is different
                    LaunchedEffect(genAIResult) {
                        val newNutriCoachTips = NutriCoachTips(patientId = userID, content = genAIResult)
                        nutriCoachViewModel.insertTips(newNutriCoachTips)
                    }
                }
            }

            val scrollState = rememberScrollState()

            Box(
                modifier = Modifier
                    .height(230.dp)
                    .fillMaxWidth()
                    .verticalScroll(scrollState)
            ) {
                Text(
                    text = result,
                    color = textColor
                )
            }

            if(showDialog){
                AlertDialog(
                    onDismissRequest = {
                        nutriCoachViewModel.updateShowDialog(false)
                    },
                    title = { Text(text = "AI Tips",
                        fontWeight = FontWeight.Bold,
                        fontSize = 20.sp) },
                    text = {
                        Box(
                            modifier = Modifier
                                .width(400.dp)
                                .height(500.dp)
                        ) {
                            ListTips(nutriCoachViewModel, userID)
                        }
                    },
                    confirmButton = {
                        Button(onClick = {
                            nutriCoachViewModel.updateShowDialog((false))
                        },
                            shape = RoundedCornerShape(8.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Color(0xFF802BE8)
                            )){
                            Text("Done")
                        }
                    }
                )
            }
        }
    }
}

@Composable
fun FruitInfoSection(fruitInput: String, nutriCoachViewModel: NutriCoachViewModel){
    val fruitInfo by nutriCoachViewModel.fruitInfo.collectAsState()

    Column(modifier = Modifier.fillMaxWidth()){
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ){
            OutlinedTextField(
                value = fruitInput,
                onValueChange = { nutriCoachViewModel.updateFruitInput(it) },
                label = { Text("Fruit Name") },
                shape = RoundedCornerShape(20.dp),
                modifier = Modifier
                    .weight(1f)
                    .padding(end = 8.dp)
            )

            Button(
                onClick = {
                    nutriCoachViewModel.getFruitInfo()
                },
                shape = RoundedCornerShape(8.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF802BE8)
                ),
                modifier = Modifier.height(50.dp)
            ) {
                Icon(Icons.Default.Search, contentDescription = "Search icon")
                Spacer(modifier = Modifier.width(4.dp))
                Text("Details")
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        fruitInfo?.let {
            InfoRow("family", it.family)
            InfoRow("calories", it.nutritions["calories"]?.toString() ?: "N/A")
            InfoRow("fat", it.nutritions["fat"]?.toString() ?: "N/A")
            InfoRow("sugar", it.nutritions["sugar"]?.toString() ?: "N/A")
            InfoRow("carbohydrates", it.nutritions["carbohydrates"]?.toString() ?: "N/A")
            InfoRow("protein", it.nutritions["protein"]?.toString() ?: "N/A")
        }

        Spacer(Modifier.height(16.dp))
        HorizontalDivider(thickness = 1.dp, color = Color.LightGray)

    }
}

@Composable
fun InfoRow(label: String, value: String){
    Row (
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
            .border(1.dp, Color.LightGray, shape = RoundedCornerShape(8.dp))
            .padding(8.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = "$label:",
            fontWeight = FontWeight.Bold
        )
        Text(
            text = value,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
fun ListTips(nutriCoachViewModel: NutriCoachViewModel, patientID: Int){

    nutriCoachViewModel.refreshTips()

    val tips by nutriCoachViewModel.getTipsByID(patientID).collectAsState(initial = emptyList())

    if(tips.isEmpty()){
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ){
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ){
                Text(text = "No tips available",
                    fontSize = 22.sp)
                Spacer(modifier = Modifier.height(16.dp))
                Text(text = "Click 'Motivational Message(AI)' to get one",
                    fontSize = 14.sp)
            }
        }
    } else {
        LazyColumn (
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ){
            items(tips) { tip ->
                TipsCard(tip)
            }
        }
    }
}

@Composable
fun TipsCard(tips: NutriCoachTips){
    Card (
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation =  4.dp)
    ){
        Column(
            modifier = Modifier.fillMaxSize()
                .padding(16.dp)
        ){
            Text(tips.content)
        }
    }
}

