package com.example.tomato.view.screens

import android.widget.Toast
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.tomato.view.Colors
import com.google.firebase.Firebase
import com.google.firebase.firestore.firestore


@Composable
@Preview(showSystemUi = true)
fun ShowSignUpScreen(){
    val navController = rememberNavController()
    SignUpScreen(modifier = Modifier, navController)
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SignUpScreen(modifier: Modifier, navController : NavController){

    var nickName by rememberSaveable { mutableStateOf("") }
    var eMail by rememberSaveable { mutableStateOf("") }
    var password by rememberSaveable { mutableStateOf("") }
    var confirmPassword by rememberSaveable { mutableStateOf("") }
    val context = LocalContext.current


    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Colors.background)
           ,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
//        CustomTextField(nickName, { nickName = it}, "Enter Nick Name")
//
//        Spacer(Modifier.height(10.dp))
//
//        CustomTextField(eMail, { eMail = it}, "Enter Email")
//
//        Spacer(Modifier.height(10.dp))
//
//        CustomTextField(password, { password = it}, "Enter Password")
//
//        Spacer(Modifier.height(10.dp))
//
//        CustomTextField(confirmPassword, { confirmPassword = it}, "Enter Confirm Password")


        if (password == confirmPassword && password.isNotEmpty() && confirmPassword.isNotEmpty()) {
            Text(text = "Passwords Matched", color = Color.Green)
        }

        Spacer(Modifier.height(20.dp))

        Button(
            onClick = {
                if (eMail.isNotEmpty() &&
                    password.isNotEmpty() &&
                    confirmPassword.isNotEmpty() &&
                    nickName.isNotEmpty()
                ) {

                    val db = Firebase.firestore
                    val usersCollection = db.collection("users")

                    usersCollection.whereEqualTo("email", eMail).get()
                        .addOnSuccessListener { snapshot ->
                            if (snapshot.isEmpty) {

                                val userData = hashMapOf(
                                    "nickName" to nickName,
                                    "email" to eMail,
                                    "password" to confirmPassword
                                )

                                usersCollection.add(userData)
                                    .addOnSuccessListener {
                                        Toast.makeText(context, "Sign Up Successful", Toast.LENGTH_SHORT).show()
                                    }
                                    .addOnFailureListener { e ->
                                        Toast.makeText(context, "${e.message}", Toast.LENGTH_SHORT).show()
                                    }
                            } else {
                                Toast.makeText(context, "User already registered", Toast.LENGTH_SHORT).show()
                            }
                        }

                } else {
                    Toast.makeText(context, "Please fill all fields", Toast.LENGTH_SHORT).show()
                }
            },
            shape = RoundedCornerShape(5.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Colors.theme
            ),
            border = BorderStroke(1.dp, Color.Gray),
            modifier = Modifier
                .width(150.dp)
                .height(50.dp),
        ) {
            Text(text = "Sign Up")
        }


    }

}