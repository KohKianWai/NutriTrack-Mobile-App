package com.fit2081.assignment1kohkianwai34154965

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModelProvider
import com.fit2081.assignment1kohkianwai34154965.data.AuthManager
import com.fit2081.assignment1kohkianwai34154965.data.patients.Patient
import com.fit2081.assignment1kohkianwai34154965.data.patients.PatientsViewModel
import com.fit2081.assignment1kohkianwai34154965.ui.theme.Assignment1KohKianWai34154965Theme
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import java.io.BufferedReader
import java.io.InputStreamReader

class LoginScreenActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val patientsViewModel: PatientsViewModel = ViewModelProvider(
                this, PatientsViewModel.PatientsViewModelFactory(this@LoginScreenActivity)
            )[PatientsViewModel::class.java]
            Assignment1KohKianWai34154965Theme {
                LoginScreen(patientsViewModel)
            }
        }
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LoginScreen(patientsViewModel: PatientsViewModel){

    val context = LocalContext.current
    var expanded by remember { mutableStateOf(false) }
    // ID selected by the user
    val selectedID by patientsViewModel.selectedID.collectAsState()
    val selectedIDError by patientsViewModel.selectedIDError.collectAsState()

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ){
        Column (modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Top){

            Spacer(modifier = Modifier.height(84.dp))

            // Title: Log in
            Text (text = "Log in",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold)

            Spacer(modifier = Modifier.height(30.dp))

            // User ID input field
            ExposedDropdownMenuBox(
                expanded = expanded,
                onExpandedChange = {
                    expanded = !expanded
                }
            ) {
                OutlinedTextField(
                    value = selectedID,
                    onValueChange = { },
                    // Makes the text field non-editable
                    readOnly = true,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(65.dp)
                        // Anchors the dropdown menu to this text field
                        .menuAnchor(),
                    label = { Text(
                        text = "My ID (Provided by your Clinician)",
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp)
                            },
                    placeholder = { Text("Select your ID", color = Color.LightGray) },
                    shape = RoundedCornerShape(8.dp),
                    isError = selectedIDError,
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
                    val registeredIDs by patientsViewModel.getRegisteredID().collectAsState(initial = emptyList())
                    registeredIDs.forEach { userID ->
                        DropdownMenuItem(
                            text = { Text(userID.toString()) },
                            onClick = {
                                patientsViewModel.updateSelectedID(userID.toString())
                                expanded = false
                                patientsViewModel.updateSelectedIDError(false) // Clear error when a valid ID is selected
                            }
                        )
                    }
                }
            }
            // Show an error when the user did not select an ID and press Continue button
            if (selectedIDError) {
                Text(
                    text = "Please select a valid ID",
                    color = MaterialTheme.colorScheme.error,
                    modifier = Modifier
                        .padding(top = 4.dp)
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            val password by patientsViewModel.password.collectAsState()
            val passwordError by patientsViewModel.passwordError.collectAsState()
            var attemptedLogin by remember { mutableStateOf(false) }

            // password input field
            OutlinedTextField(
                value = password,
                onValueChange = {
                    patientsViewModel.updatePassword(it)
                    if (attemptedLogin && it.isNotBlank()) {
                        patientsViewModel.updatePasswordError(false) // clear error as user starts typing again
                    }
                                },
                label = {
                    Text(text = "Password",
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp)
                        },
                placeholder = { Text("Enter your password", color = Color.LightGray) },
                // show error (highlight the border) if the input is wrong
                isError = passwordError && attemptedLogin,
                shape = RoundedCornerShape(8.dp),
                // Modifies the keyboard type to only allow numbers.
                visualTransformation = PasswordVisualTransformation(),
                modifier = Modifier
                    .fillMaxWidth()
            )
            if(passwordError && attemptedLogin){
                if(password.isBlank()){
                    Text(
                        text = "Password cannot be empty",
                        color = MaterialTheme.colorScheme.error,
                        modifier = Modifier
                            .padding(top = 4.dp)
                    )
                } else {
                    Text(
                        text = "Invalid password",
                        color = MaterialTheme.colorScheme.error,
                        modifier = Modifier
                            .padding(top = 4.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Disclaimer text
            Text (text = "This app is only for pre-registered users. " +
                "Please enter your ID and password or Register to claim your account on your " +
                    "first visit",
                fontSize = 14.sp,
                modifier = Modifier
                    .fillMaxWidth()
                )

            Spacer(modifier = Modifier.height(16.dp))

            // Continue button
            Button(
                onClick = {
                    attemptedLogin = true
                    patientsViewModel.LoginValidation(
                        selectedID = selectedID,
                        password = password,
                        context = context,
                        onLoginSuccess = { intent ->
                            Toast.makeText(context, "Login Successful", Toast.LENGTH_LONG).show()
                            context.startActivity(intent)
                        },
                        onLoginError = { errorMessage ->
                            Toast.makeText(context, errorMessage, Toast.LENGTH_LONG).show()
                        }
                    )
                },
                modifier = Modifier
                    .padding(top = 16.dp)
                    .fillMaxWidth()
                    .height(55.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF802BE8)
                )
            ){
                Text("Continue", fontSize = 18.sp)
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Register button
            Button(
                onClick = {
                    context.startActivity(Intent(context, RegisterScreenActivity::class.java))
                },
                modifier = Modifier
                    .padding(top = 16.dp)
                    .fillMaxWidth()
                    .height(55.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF802BE8)
                )
            ) {
                Text("Register", fontSize = 18.sp)
            }

            Spacer(Modifier.height(30.dp))
            HorizontalDivider(thickness = 1.dp, color = Color.LightGray)
        }
    }
}





