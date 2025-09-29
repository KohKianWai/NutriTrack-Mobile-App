package com.fit2081.assignment1kohkianwai34154965

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.AccountBox
import androidx.compose.material.icons.filled.Face
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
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
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.fit2081.assignment1kohkianwai34154965.data.AuthManager
import com.fit2081.assignment1kohkianwai34154965.data.network.UiState
import com.fit2081.assignment1kohkianwai34154965.data.settings.SettingsViewModel
import com.fit2081.assignment1kohkianwai34154965.ui.theme.Assignment1KohKianWai34154965Theme

class SettingsScreenActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val userID = AuthManager.getPatientID()
            val settingsViewModel: SettingsViewModel = ViewModelProvider(
                this, SettingsViewModel.SettingsViewModelFactory(this@SettingsScreenActivity)
            )[SettingsViewModel::class.java]
            Assignment1KohKianWai34154965Theme {
                val navController: NavHostController = rememberNavController()
                NavHost(
                    navController = navController,
                    startDestination = "settings"
                ){
                    composable("settings"){
                        if(userID != null){
                            SettingsScreen(settingsViewModel, userID.toInt(), navController)
                        }
                    }
                    composable("clinician_login") {
                        ClinicianLoginScreen(settingsViewModel, navController)
                    }
                    composable("clinician_dashboard") {
                        ClinicianDashboard(settingsViewModel, navController)
                    }
                }
                }
            }
        }
    }


@Composable
fun SettingsScreen(settingsViewModel: SettingsViewModel, userID: Int, navController: NavHostController){

    var selectedTab by remember { mutableStateOf(3) }
    val context = LocalContext.current

    LaunchedEffect(userID) {
       settingsViewModel.loadPatientData(userID)
    }

    val patientName by settingsViewModel.patientName.collectAsState()
    val patientPhoneNumber by settingsViewModel.phoneNumber.collectAsState()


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
        ) {
            Spacer(modifier = Modifier.height(24.dp))

            Text (text = "Settings",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .fillMaxWidth()
                    .wrapContentWidth(Alignment.CenterHorizontally))

            Spacer(modifier = Modifier.height(16.dp))

            Text (text = "ACCOUNT",
                fontSize = 14.sp,
                color = Color.Gray,
                fontWeight = FontWeight.Bold)

            Spacer(modifier = Modifier.height(24.dp))

            InfoRow(
                icon = Icons.Default.Person,
                contentDescription = "User icon",
                info = patientName
            )

            InfoRow(
                icon = Icons.Default.Phone,
                contentDescription = "Phone icon",
                info = patientPhoneNumber
            )

            InfoRow(
                icon = Icons.Default.AccountBox,
                contentDescription = "ID icon",
                info = "ID: $userID"
            )

            Spacer(modifier = Modifier.height(8.dp))
            HorizontalDivider(thickness = 1.dp, color = Color.LightGray)
            Spacer(modifier = Modifier.height(30.dp))

            Text (text = "OTHER SETTINGS",
                fontSize = 14.sp,
                color = Color.Gray,
                fontWeight = FontWeight.Bold)

            Spacer(modifier = Modifier.height(24.dp))

            SettingsRow(
                icon = Icons.AutoMirrored.Filled.ExitToApp,
                info = "Logout"
            ) {
                AuthManager.logout()
                context.startActivity(Intent(context, LoginScreenActivity::class.java))
            }

            SettingsRow(
                icon = Icons.Default.Person,
                info = "Clinician Login"
            ){
                navController.navigate("clinician_login")
            }

        }
    }
}

@Composable
fun InfoRow(icon: ImageVector, contentDescription: String, info: String){
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.padding(vertical = 4.dp, horizontal = 8.dp)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = contentDescription,
            modifier = Modifier.size(28.dp)
        )
        Spacer(modifier = Modifier.width(20.dp))
        Text(text = info,
            fontSize = 18.sp)
    }

    Spacer(modifier = Modifier.height(16.dp))
}

@Composable
fun SettingsRow(icon: ImageVector, info: String, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(vertical = 12.dp, horizontal = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                imageVector = icon,
                contentDescription = "$info icon",
                modifier = Modifier.size(30.dp)
            )
            Spacer(modifier = Modifier.width(20.dp))
            Text(text = info,
                fontSize = 18.sp)
        }
        Icon(
            imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
            contentDescription = "Go to $info"
        )
    }

    Spacer(modifier = Modifier.height(16.dp))
}

@Composable
fun ClinicianLoginScreen(settingsViewModel: SettingsViewModel, navController: NavHostController){
    var selectedTab by remember { mutableStateOf(3) }
    val context = LocalContext.current
    val clinicianKey by settingsViewModel.clinicianKey.collectAsState()
    var clinicianKeyError by remember { mutableStateOf(false) }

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
                    }
                )
            }
        }
    ) { innerPadding ->
        Column (
            modifier = Modifier
                .padding(innerPadding)
                .padding(horizontal = 12.dp)
                .fillMaxSize(),
            horizontalAlignment = Alignment.Start
        ) {
            Spacer(modifier = Modifier.height(24.dp))

            Text (text = "Clinician Login",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .fillMaxWidth()
                    .wrapContentWidth(Alignment.CenterHorizontally))

            Spacer(modifier = Modifier.height(30.dp))

            OutlinedTextField(
                value = clinicianKey,
                onValueChange = {
                    settingsViewModel.updateClinicianKey(it)
                    if(it.isNotBlank()){
                        clinicianKeyError = false
                    }
                },
                label = {
                    Text(text = "Clinician Key",
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp)
                },
                placeholder = { Text("Enter your clinician key", color = Color.LightGray) },
                // show error (highlight the border) if the input is wrong
                isError = clinicianKeyError,
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier
                    .fillMaxWidth()
            )
            if(clinicianKeyError){
                Text(
                    text = "Invalid key",
                    color = MaterialTheme.colorScheme.error,
                    modifier = Modifier
                        .padding(top = 4.dp)
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Button(
                onClick = {
                    clinicianKeyError = clinicianKey != "dollar-entry-apples"
                    if(!clinicianKeyError){
                        settingsViewModel.updateClinicianKey("") // clear the textfield
                        navController.navigate("clinician_dashboard")
                    }
                },
                modifier = Modifier
                    .padding(top = 16.dp)
                    .fillMaxWidth()
                    .height(50.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF802BE8))
            ) {
                Text(text = "Clinician Login",
                    fontSize = 16.sp)
            }
        }
    }
}

@SuppressLint("DefaultLocale")
@Composable
fun ClinicianDashboard(settingsViewModel: SettingsViewModel, navController: NavHostController){
    var selectedTab by remember { mutableStateOf(3) }
    val context = LocalContext.current
    val averageMaleMark by settingsViewModel.averageHEIFAScoreMale.collectAsState()
    val averageFemaleMark by settingsViewModel.averageHEIFAScoreFemale.collectAsState()
    val uiState by settingsViewModel.uiState.collectAsState()
    val result by settingsViewModel.result.collectAsState()

    Scaffold(
        floatingActionButton = {Button(
            onClick = {
                navController.navigate("settings")
            },
            shape = RoundedCornerShape(8.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF802BE8)
            ),
        ) {
            Text("Done")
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
        ) {
            Spacer(modifier = Modifier.height(24.dp))

            Text (text = "Clinician Dashboard",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .fillMaxWidth()
                    .wrapContentWidth(Alignment.CenterHorizontally))

            Spacer(modifier = Modifier.height(16.dp))

            InfoRow(label = "Average HEIFA (Male)", value = String.format("%.1f", averageMaleMark))
            InfoRow(label = "Average HEIFA (Female)", value = String.format("%.1f", averageFemaleMark))

            Spacer(modifier = Modifier.height(16.dp))
            HorizontalDivider(thickness = 1.dp, color = Color.LightGray)

            Spacer(modifier = Modifier.height(12.dp))

            Button(onClick = {
                settingsViewModel.sendDataToAI()
            },
                shape = RoundedCornerShape(8.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF802BE8)
                ),
                modifier = Modifier.align(Alignment.CenterHorizontally)
            ) {
                Icon(Icons.Default.Search, contentDescription = "Search icon")
                Spacer(modifier = Modifier.width(4.dp))
                Text("Find Data Pattern")
            }

            if(uiState is UiState.Loading){
                CircularProgressIndicator(modifier = Modifier.align(Alignment.CenterHorizontally))
            } else {
                if(uiState is UiState.Error){
                    settingsViewModel.updateResult((uiState as UiState.Error).errorMessage)
                }
                else if(uiState is UiState.Success){
                    val genAIResult = (uiState as UiState.Success).outputString
                    settingsViewModel.updateResult(genAIResult)

                    LazyColumn(
                        modifier = Modifier
                            .height(500.dp)
                            .padding(horizontal = 16.dp),
                        contentPadding = PaddingValues(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ){
                        items(result.split("\n\n")){ item ->
                            Card (
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 8.dp),
                                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
                                shape = RoundedCornerShape(12.dp)
                            ){
                                Column(
                                    modifier = Modifier.fillMaxSize()
                                        .padding(16.dp)
                                ){
                                    Text(item)
                                }
                            }

                        }
                    }
                }
            }

        }
    }
}