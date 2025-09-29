package com.fit2081.assignment1kohkianwai34154965

import android.content.Intent
import android.content.Intent.ACTION_SEND
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Face
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.NavigationBarItem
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
import androidx.compose.ui.unit.max
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModelProvider
import com.fit2081.assignment1kohkianwai34154965.data.AuthManager
import com.fit2081.assignment1kohkianwai34154965.data.patients.PatientsViewModel
import com.fit2081.assignment1kohkianwai34154965.ui.theme.Assignment1KohKianWai34154965Theme

class InsightsScreenActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val userID = AuthManager.getPatientID()
            val patientsViewModel: PatientsViewModel = ViewModelProvider(
                this, PatientsViewModel.PatientsViewModelFactory(this@InsightsScreenActivity)
            )[PatientsViewModel::class.java]
            Assignment1KohKianWai34154965Theme {
                if(userID != null){
                    InsightsScreen(patientsViewModel, userID.toInt())
                }
            }
        }
    }
}

@Composable
fun InsightsScreen(patientsViewModel: PatientsViewModel, userID: Int) {

    var selectedTab by remember { mutableStateOf(1) }
    val context = LocalContext.current

    val foodCategories = listOf("Vegetables", "Fruits", "Grains & Cereals",
                                "Whole Grains", "Meat & Alternatives",
                                "Dairy", "Water", "Unsaturated Fats",
                                "Sodium", "Sugar", "Alcohol", "Discretionary Foods",
                                "Saturated Fats")

    LaunchedEffect(userID) {
        patientsViewModel.loadPatientData(userID)
    }

    // retrieve all the HEIFA score from the database
    val totalScore by patientsViewModel.totalHEIFAScore.collectAsState()
    val vegetablesScore by patientsViewModel.vegetablesHEIFAScore.collectAsState()
    val fruitsScore by patientsViewModel.fruitHEIFAScore.collectAsState()
    val grainsAndCerealsScore by patientsViewModel.grainsAndCerealsHEIFAScore.collectAsState()
    val wholeGrainsScore by patientsViewModel.wholeGrainsHEIFAScore.collectAsState()
    val meatsAndAlternativesScore by patientsViewModel.meatAndAlternativesHEIFAScore.collectAsState()
    val dairyScore by patientsViewModel.dairyAndAlternativesHEIFAScore.collectAsState()
    val waterScore by patientsViewModel.waterHEIFAScore.collectAsState()
    val unsaturatedFatsScore by patientsViewModel.unsaturatedFatHEIFAScore.collectAsState()
    val sodiumScore by patientsViewModel.sodiumHEIFAScore.collectAsState()
    val sugarScore by patientsViewModel.sugarHEIFAScore.collectAsState()
    val alcoholScore by patientsViewModel.alcoholHEIFAScore.collectAsState()
    val discretionaryFoodsScore by patientsViewModel.discretionaryHEIFAScore.collectAsState()
    val saturatedFatsScore by patientsViewModel.saturatedFatHEIFAScore.collectAsState()


    // list containing progress bar value (HEIFA score for each foods)
    val progressBarValue = listOf(vegetablesScore, fruitsScore, grainsAndCerealsScore,
                                  wholeGrainsScore, meatsAndAlternativesScore,
                                  dairyScore, waterScore,
                                  unsaturatedFatsScore, sodiumScore, sugarScore,
                                  alcoholScore, discretionaryFoodsScore, saturatedFatsScore)

    Scaffold(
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
                        val intent = Intent(context, NutriCoachScreenActivity::class.java)
                        context.startActivity(intent)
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
                .padding(horizontal = 8.dp)
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Insights: Food Score",
                fontWeight = FontWeight.Bold,
                fontSize = 20.sp
            )

            Spacer(modifier = Modifier.height(20.dp))

            // All the progress bar
            foodCategories.forEachIndexed{ index, category ->
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp)
                ){
                    Text(
                        text = category,
                        modifier = Modifier.width(100.dp),
                        fontSize = 14.sp,
                    )

                    val maxScore = patientsViewModel.getMaxScoreForCategory(category)
                    val progress = progressBarValue[index].toFloat() / maxScore
                    LinearProgressIndicator(
                        progress = {
                            progress
                                   } ,
                        modifier = Modifier
                            .width(234.dp)
                            .height(6.dp),
                        color = Color(0xFF802BE8),
                        trackColor = Color(0xFFD1C4E9) // Light purple for background
                    )

                    Text(
                        text = "${progressBarValue[index]}/${maxScore.toInt()}"
                                ,
                        modifier = Modifier.padding(start = 8.dp),
                        fontSize = 14.sp
                    )


                }
            }
            Spacer(modifier = Modifier.height(20.dp))

            // Total Score
            Text(
                text = "Total Food Quality Score",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .align(Alignment.Start)
                    .padding(horizontal = 8.dp)
            )

            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 6.dp)
                    .padding(horizontal = 8.dp)
            ){
                LinearProgressIndicator(
                    progress = { totalScore.toFloat() / 100f },
                    modifier = Modifier.weight(1f),
                    color = Color(0xFF802BE8),
                    trackColor = Color(0xFFD1C4E9)
                )

                Text(
                    text = "${totalScore}/100",
                    modifier = Modifier.padding(start = 16.dp),
                    fontSize = 14.sp
                )
            }
            Spacer(modifier = Modifier.height(10.dp))

            // Share with someone button
            patientsViewModel.updateShareText(totalScore)
            val shareScore by patientsViewModel.shareText.collectAsState()
            Button(
                onClick = {
                    val shareIntent = Intent(ACTION_SEND)
                    shareIntent.type = "text/plain"
                    shareIntent.putExtra(Intent.EXTRA_TEXT, shareScore)
                    context.startActivity(Intent.createChooser(shareIntent, "Share text via"))
                },
                shape = RoundedCornerShape(8.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF802BE8)),
            ){
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.Share,
                        contentDescription = "Share icon",
                        modifier = Modifier.size(20.dp),
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Share with someone",
                        fontSize = 14.sp,
                    )
                }
            }

            // Improve my diet button
            Button(
                onClick = {
                    val intent = Intent(context, NutriCoachScreenActivity::class.java)
                    context.startActivity(intent)
                },
                shape = RoundedCornerShape(8.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF802BE8)),
                modifier = Modifier.padding(top = 4.dp)
            ){
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.Build,
                        contentDescription = "Settings icon",
                        modifier = Modifier.size(20.dp),
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Improve my diet!",
                        fontSize = 14.sp,
                    )
                }
            }
        }
    }
}

