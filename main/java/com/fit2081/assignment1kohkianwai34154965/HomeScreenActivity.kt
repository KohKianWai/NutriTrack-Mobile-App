package com.fit2081.assignment1kohkianwai34154965

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Face
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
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
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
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

class HomeScreenActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val patientID = AuthManager.getPatientID()
            val patientsViewModel: PatientsViewModel = ViewModelProvider(
                this, PatientsViewModel.PatientsViewModelFactory(this@HomeScreenActivity)
            )[PatientsViewModel::class.java]
            Assignment1KohKianWai34154965Theme {
                if(patientID != null){
                    HomeScreen(patientsViewModel, patientID)
                }
                }
            }
        }
    }

@Composable
fun HomeScreen(patientsViewModel: PatientsViewModel, userID: Int){

    val context = LocalContext.current
    var selectedTab by remember { mutableStateOf(0) }

    LaunchedEffect(userID) {
        patientsViewModel.loadPatientData(userID)
    }

    val patientName by patientsViewModel.patientName.collectAsState()
    val score by patientsViewModel.totalHEIFAScore.collectAsState()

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
                    // determines whether the item is currently
                    // active (highlighted) or inactive (normal state)
                    selected = selectedTab == 0,
                    onClick = {
                        selectedTab = 0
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
    ){ innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .padding(horizontal = 16.dp)
                .fillMaxSize()
        ){
            Text(
                text = "Hello,",
                color = Color.Gray,
                fontSize = 16.sp
            )

            // show patient name
            Text(
                text = patientName,
                fontWeight = FontWeight.Bold,
                fontSize = 40.sp
            )

            Row(
                modifier = Modifier
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ){
                Text(
                    text = "You've already filled in your Food Intake Questionnaire, " +
                            "but you can change details here:",
                    fontSize = 12.sp,
                    modifier = Modifier.weight(1f) // Let the text take up the available space
                )

                // Edit button
                Button(
                    onClick = {
                        val intent = Intent(context, QuestionnaireActivity::class.java)
                        context.startActivity(intent)
                    },
                    shape = RoundedCornerShape(8.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF802BE8)
                    ),
                    modifier = Modifier.wrapContentWidth()
                ){
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Edit,
                            contentDescription = "Edit",
                            modifier = Modifier.size(18.dp),
                            tint = Color.White
                        )
                        Spacer(modifier = Modifier.width(4.dp)) // Space between icon and text
                        Text("Edit")
                    }
                }
            }

            // Food plate image
            Image(
                painter = painterResource(id = R.drawable.food_plate),
                contentDescription = "Food plate image",
                modifier = Modifier
                    .padding(top = 8.dp)
                    .size(280.dp)
                    .align(Alignment.CenterHorizontally)
            )

            Row(
                modifier = Modifier
                    .fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ){
                Text(
                    text = "My Score",
                    fontWeight = FontWeight.Bold,
                    fontSize = 20.sp,
                    modifier = Modifier
                        .weight(1f)
                )

                // See all scores button (navigate to Insight Screen)
                Button(
                    onClick = {
                        val intent = Intent(context, InsightsScreenActivity::class.java)
                        context.startActivity(intent)
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.White)
                ){
                    Text(
                        text = "See all scores  >",
                        color = Color.Gray
                    )
                }
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
            ){
                // Arrow up icon
                Image(
                    painter = painterResource(id = R.drawable.arrow_up),
                    contentDescription = "Arrow up icon",
                    modifier = Modifier
                        .size(50.dp)
                )

                Spacer(modifier = Modifier.width(8.dp))

                Text(
                    text = "Your Food Quality score",
                    fontSize = 16.sp
                )

                Spacer(modifier = Modifier.weight(1f))


                Text(
                    text = "$score/100",
                    fontSize = 16.sp,
                    color = Color(0xFF4CAF50),
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier
                        .padding(end = 16.dp)
                )
            }

            Spacer(modifier = Modifier.height(36.dp))
            HorizontalDivider(thickness = 1.dp, color = Color.LightGray)
            Spacer(modifier = Modifier.height(20.dp))

            // Explanation text
            Text(
                text = "What is the Food Quality Score?",
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp,
            )

            Text(
                text = "Your Food Quality Score provides a snapshot of how well your " +
                    "eating patterns align with established food guidelines, " +
                    "helping you identify both strengths and opportunities for " +
                    "improvement in your diet.",
                fontSize = 13.sp,
                lineHeight = 20.sp,
                modifier = Modifier.padding(top = 4.dp)
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "This personalized measurement considers various food " +
                        "groups including vegetables, fruits, whole grains, " +
                        "and proteins to give you practical insights for " +
                        "making healthier food choices.",
                fontSize = 13.sp,
                lineHeight = 20.sp,
            )
        }
    }
}
