package com.fit2081.assignment1kohkianwai34154965

import android.content.Intent
import android.os.Bundle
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
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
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
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModelProvider
import com.fit2081.assignment1kohkianwai34154965.data.AuthManager
import com.fit2081.assignment1kohkianwai34154965.data.patients.Patient
import com.fit2081.assignment1kohkianwai34154965.data.patients.PatientsViewModel
import com.fit2081.assignment1kohkianwai34154965.ui.theme.Assignment1KohKianWai34154965Theme
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.runBlocking

class RegisterScreenActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val patientsViewModel: PatientsViewModel = ViewModelProvider(
                this, PatientsViewModel.PatientsViewModelFactory(this@RegisterScreenActivity)
            )[PatientsViewModel::class.java]
            Assignment1KohKianWai34154965Theme {
                    RegisterScreen(patientsViewModel)
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RegisterScreen(patientsViewModel: PatientsViewModel){

    val context = LocalContext.current
    var expanded by remember { mutableStateOf(false) }
    val selectedID by patientsViewModel.selectedID.collectAsState()
    val selectedIDError by patientsViewModel.selectedIDError.collectAsState()

    Column (
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top
    ){
        Spacer(modifier = Modifier.height(24.dp))

        Text (text = "Register",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold)

        Spacer(modifier = Modifier.height(20.dp))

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
                val unregisteredIDs by patientsViewModel.getUnregisteredID().collectAsState(initial = emptyList())
                unregisteredIDs.forEach { userID ->
                    DropdownMenuItem(
                        text = { Text(userID.toString()) },
                        onClick = {
                            patientsViewModel.updateSelectedID(userID.toString())
                            expanded = false
                            patientsViewModel.updateSelectedIDError(false)// Clear error when a valid ID is selected
                        }
                    )
                }
            }
        }

        if (selectedIDError) {
            Text(
                text = "Please select a valid ID",
                color = MaterialTheme.colorScheme.error,
                modifier = Modifier
                    .padding(top = 4.dp)
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        val patientName by patientsViewModel.patientName.collectAsState()
        val isPatientNameValid by patientsViewModel.isNameValid.collectAsState()

        OutlinedTextField(
            value = patientName,
            onValueChange = {
                patientsViewModel.updatePatientName(it)
                if(it.isNotBlank()){
                    patientsViewModel.updateIsNameValid(true)
                }
            },
            label = {
                Text(text = "Name",
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp)
            },
            placeholder = { Text("Enter your name", color = Color.LightGray) },
            // show error (highlight the border) if the input is wrong
            isError = (!isPatientNameValid),
            shape = RoundedCornerShape(8.dp),
            // Modifies the keyboard type to only allow numbers.
            modifier = Modifier
                .fillMaxWidth()
        )
        if(!isPatientNameValid){
            Text(
                text = "Invalid name (Name must not be blank or contain numbers or symbols)",
                color = MaterialTheme.colorScheme.error,
                modifier = Modifier.padding(top = 4.dp)
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        // User phone number
        val phoneNumber by patientsViewModel.phoneNumber.collectAsState()
        val phoneNumberError by patientsViewModel.phoneNumberError.collectAsState()

        OutlinedTextField(
            value = phoneNumber,
            onValueChange = {
                patientsViewModel.updatePhoneNumber(it)
                if(it.isNotBlank()){
                    patientsViewModel.updatePhoneNumberError(false)
                }
            },
            label = {
                Text(text = "Phone number",
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp)
            },
            placeholder = { Text("Enter your phone number", color = Color.LightGray) },
            // show error (highlight the border) if the input is wrong
            isError = phoneNumberError,
            shape = RoundedCornerShape(8.dp),
            // Modifies the keyboard type to only allow numbers.
            keyboardOptions =
            KeyboardOptions.Default.copy(keyboardType = KeyboardType.Number),
            modifier = Modifier
                .fillMaxWidth()
        )
        // if phone number does not match the id or did not exist, display error message
        if(phoneNumberError){
            Text(
                text = "Invalid phone number",
                color = MaterialTheme.colorScheme.error,
                modifier = Modifier
                    .padding(top = 4.dp)
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        val password by patientsViewModel.password.collectAsState()
        val confirmPassword by patientsViewModel.confirmPassword.collectAsState()
        val isPasswordEquivalent by patientsViewModel.isPasswordEquivalent.collectAsState()
        val isPasswordHasValidLength by patientsViewModel.isPasswordLengthValid.collectAsState()

        OutlinedTextField(
            value = password,
            onValueChange = {
                patientsViewModel.updatePassword(it)
                if (it.isNotBlank()) {
                    patientsViewModel.updateIsPasswordLengthValid(true)
                }
            },
            label = {
                Text(text = "Password",
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp)
            },
            placeholder = { Text("Enter your password", color = Color.LightGray) },
            // show error (highlight the border) if the input is wrong
            shape = RoundedCornerShape(8.dp),
            isError = !isPasswordHasValidLength,
            // show input text as dot
            visualTransformation = PasswordVisualTransformation(),
            modifier = Modifier
                .fillMaxWidth()
        )
        if(!isPasswordHasValidLength){
            Text(
                text = "Password must have at least 8 characters",
                color = MaterialTheme.colorScheme.error,
                modifier = Modifier
                    .padding(top = 4.dp)
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = confirmPassword,
            onValueChange = {
                if(it.isNotBlank()){
                    patientsViewModel.updateIsPasswordEquivalent(true)  // clear error when user type
                }
                patientsViewModel.updateConfirmPassword(it)
            },
            label = {
                Text(text = "Confirm Password",
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp)
            },
            placeholder = { Text("Enter your password again", color = Color.LightGray) },
            // show error (highlight the border) if the input is wrong
            shape = RoundedCornerShape(8.dp),
            visualTransformation = PasswordVisualTransformation(),
            isError = !isPasswordEquivalent,
            modifier = Modifier
                .fillMaxWidth()
        )
        if(!isPasswordEquivalent){
            Text(
                text = "Password does not match",
                color = MaterialTheme.colorScheme.error,
                modifier = Modifier
                    .padding(top = 4.dp)
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        Text (text = "This app is only for pre-registered users. " +
                "Please enter your ID, phone number and password to claim your account.",
            fontSize = 14.sp,
            modifier = Modifier
                .fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        // register button
        Button(
            onClick = {
                patientsViewModel.RegisterValidation(
                    selectedID = selectedID,
                    name = patientName,
                    phoneNumber = phoneNumber,
                    password = password,
                    confirmPassword = confirmPassword,
                    context = context,
                    onRegisterSuccess = { intent ->
                        Toast.makeText(context, "Register Successful", Toast.LENGTH_LONG).show()
                        context.startActivity(intent)
                    },
                    onRegisterError = { errorMessage ->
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
            Text("Register", fontSize = 18.sp)
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Login button
        Button(
            onClick = {
                context.startActivity(Intent(context, LoginScreenActivity::class.java))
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
            Text("Login", fontSize = 18.sp)
        }

        Spacer(Modifier.height(30.dp))
        HorizontalDivider(thickness = 1.dp, color = Color.LightGray)

    }
}

