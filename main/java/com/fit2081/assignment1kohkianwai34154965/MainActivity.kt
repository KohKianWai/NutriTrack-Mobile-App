package com.fit2081.assignment1kohkianwai34154965

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.*
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.lifecycle.ViewModelProvider
import com.fit2081.assignment1kohkianwai34154965.data.AuthManager
import com.fit2081.assignment1kohkianwai34154965.data.foodIntakes.FoodIntake
import com.fit2081.assignment1kohkianwai34154965.data.foodIntakes.FoodIntakeViewModel
import com.fit2081.assignment1kohkianwai34154965.data.patients.Patient
import com.fit2081.assignment1kohkianwai34154965.data.patients.PatientsViewModel
import com.fit2081.assignment1kohkianwai34154965.ui.theme.Assignment1KohKianWai34154965Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        AuthManager.init(applicationContext)
        enableEdgeToEdge()
        setContent {
            Assignment1KohKianWai34154965Theme {
                    WelcomeScreen()
                }
            }
        }
    }


@Composable
fun WelcomeScreen(){
    Column ( modifier = Modifier
        .fillMaxSize()
        .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
        ){
        // App Name
        Text(
            text = "NutriTrack",
            fontSize = 40.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(top = 16.dp)
        )
        // App Logo
        Image(
            painter = painterResource(id = R.drawable.nutritrack_logo),
            contentDescription = "App Logo",
            modifier = Modifier.size(120.dp)
        )

        Spacer(modifier = Modifier.height(14.dp))
        // Disclaimer Text
        Text(
            text = "This app provides general health and nutrition information " +
            "for educational purposes only. It is not intended as " +
            "medical advice, diagnosis, or treatment. Always consult a " +
            "qualified healthcare professional before making any " +
            "changes to your diet, exercise, or health regimen. " +
            "Use this app at your own risk. " +
            "If you’d like to an Accredited Practicing Dietitian (APD), " +
            "please visit the Monash Nutrition/Dietetics Clinic " +
            "(discounted rates for students): " +
            "https://www.monash.edu/medicine/scs/nutrition/clinics/ " +
            "nutrition" ,
            textAlign = TextAlign.Center,
            fontSize = 12.sp,
            lineHeight = 20.sp,
            fontStyle = FontStyle.Italic,
            fontWeight = FontWeight.Bold,
            modifier = Modifier
                .padding(top = 16.dp)
                .padding(horizontal = 8.dp)
                .fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(20.dp))

        // Login Button
        val context = LocalContext.current
        Button(
            onClick = {
                if(AuthManager.getPatientID() != null){
                    context.startActivity(Intent(context, HomeScreenActivity::class.java))
                } else {
                    context.startActivity(Intent(context, LoginScreenActivity::class.java))
                }
                      },
            modifier = Modifier
                .padding(top = 16.dp)
                .fillMaxWidth()
                .height(55.dp),
            // round the corner of the button
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF802BE8))
        ){
            Text("Login", fontSize = 18.sp)
        }

        Spacer(modifier = Modifier.height(34.dp))
        // TextView
        Text(
            text = "Designed by Koh Kian Wai (34154965)",
            textAlign = TextAlign.Center,
            fontSize = 14.sp,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 16.dp)
        )
    }
}

