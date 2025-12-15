package com.example.tomato.view.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.tomato.view.Colors
import com.example.tomato.viewModel.AuthViewModel

//
//@Composable
//@Preview(showBackground = true)
//fun ShowProfileScreen(){
//    val viewModel : AuthViewModel = viewModel()
////    val viewModel : UserViewModel = viewModel()
//    ProfileScreen(Modifier, viewModel)
//}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(modifier: Modifier, authViewModel: AuthViewModel) {

    val scrollState = rememberScrollState()
    val user by authViewModel.user.collectAsState()
    val context = LocalContext.current

    var name by remember(user) { mutableStateOf(user?.nickName ?: "") }
    var mobile by remember(user) { mutableStateOf(user?.mobileNumber ?: "") }
    var email by remember(user) { mutableStateOf(user?.email ?: "") }
    var dob by remember(user) { mutableStateOf(user?.dob ?: "") }
    var anniversary by remember(user) { mutableStateOf(user?.anniversary ?: "") }
    var gender by remember(user) { mutableStateOf(user?.gender ?: "") }

    val isModified = name != (user?.nickName ?: "") ||
            mobile != (user?.mobileNumber ?: "") ||
            email != (user?.email ?: "") ||
            dob != (user?.dob ?: "") ||
            anniversary != (user?.anniversary ?: "") ||
            gender != (user?.gender ?: "")

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "Your Profile",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold
                    )
                },
                navigationIcon = {
                    Icon(
                        Icons.Default.ArrowBack,
                        contentDescription = null,
                        modifier = Modifier.padding(start = 10.dp)
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFFF4F6FA)
                )
            )
        },
        bottomBar = {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background( Color(0xFFF4F6FA))
                    .padding(16.dp)
            ) {
                Button(
                    onClick = {
                        authViewModel.updateUser(
                            name = name,
                            mobile = mobile,
                            email =email,
                            dob = dob,
                            anniversary = anniversary,
                            gender = gender,
                            context = context
                        )
                    },
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp),
//                        .background(if (isModified) Colors.theme else Color.Transparent )
//                        .clip(RoundedCornerShape(12.dp)),
                    enabled = isModified,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Colors.theme,
                        contentColor = Color.White,
                        disabledContainerColor = Color.Gray.copy(alpha = 0.5f),
                        disabledContentColor = Color.White.copy(alpha = 0.7f)
                    )
                ) {
                    Text("Update profile", color = if (isModified) Color.White else Color.Gray)
                }
            }
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .padding(padding)
                .verticalScroll(scrollState)
                .fillMaxSize()
                .background(Color(0xFFF4F6FA))
        ) {

            Card(
                modifier = Modifier
                    .padding(16.dp)
                    .fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                elevation = CardDefaults.cardElevation(4.dp)
            ) {

                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.padding(20.dp)
                ) {

                    Box(
                        contentAlignment = Alignment.BottomEnd
                    ) {
                        Box(
                            modifier = Modifier
                                .size(100.dp)
                                .clip(CircleShape)
                                .background(Color(0xFFDDE7FF)),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                "Y",
                                fontSize = 36.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF2246D4)
                            )
                        }

                        Card(
                            shape = CircleShape,
                            elevation = CardDefaults.cardElevation(3.dp),
                            modifier = Modifier.size(32.dp)
                        ) {
                            Icon(
                                Icons.Default.Edit,
                                contentDescription = null,
                                modifier = Modifier.padding(6.dp),
                                tint = Color.Gray
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    ProfileTextField(
                        label = "Name",
                        value = name,
                        onValueChange = { name = it },
                        showClear = true
                    )

                    ProfileTextFieldWithChange(
                        label = "Mobile",
                        value = mobile,
                        onValueChange = { mobile = it }
                    )

                    ProfileTextFieldWithChange(
                        label = "Email",
                        value = email,
                        onValueChange = { email = it }
                    )

                    ProfileTextField(
                        label = "Date of birth",
                        value = dob,
                        onValueChange = { dob = it }
                    )

                    ProfileTextField(
                        label = "Anniversary",
                        value = anniversary,
                        onValueChange = { anniversary = it }
                    )

                    GenderDropdown(
                        selectedGender = gender,
                        onGenderSelect = { gender = it }
                    )
                }
            }
        }
    }
}

@Composable
fun ProfileTextField(
    label: String,
    value: String?,
    onValueChange: (String) -> Unit,
    showClear: Boolean = false
) {
    OutlinedTextField(
        value = value?: "",
        onValueChange = onValueChange,
        label = { Text(label) },
        trailingIcon = {
            if (showClear &&  !value.isNullOrEmpty()) {
                IconButton(onClick = { onValueChange("") }) {
                    Icon(Icons.Default.Close, contentDescription = null)
                }
            }
        },
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        shape = RoundedCornerShape(12.dp),
        singleLine = true
    )
}

@Composable
fun ProfileTextFieldWithChange(
    label: String,
    value: String?,
    onValueChange: (String) -> Unit
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp)
    ) {

        OutlinedTextField(
            value = value?:"",
            onValueChange = onValueChange,
            label = { Text(label) },
            modifier = Modifier.weight(1f),
            shape = RoundedCornerShape(12.dp),
            singleLine = true
        )

        Spacer(modifier = Modifier.width(10.dp))

        Text(
            "CHANGE",
            color = Color(0xFFE63946),
            fontWeight = FontWeight.Bold,
            modifier = Modifier.clickable { }
        )
    }
}
@Composable
fun GenderDropdown(
    selectedGender: String,
    onGenderSelect: (String) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }

    OutlinedTextField(
        value = selectedGender,
        onValueChange = {},
        label = { Text("Gender") },
        readOnly = true,
        trailingIcon = {
            IconButton(onClick = { expanded = true }) {
                Icon(Icons.Default.ArrowDropDown, contentDescription = null)
            }
        },
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        shape = RoundedCornerShape(12.dp)
    )

    DropdownMenu(
        expanded = expanded,
        onDismissRequest = { expanded = false }
    ) {
        listOf("Male", "Female", "Other").forEach { gender ->
            DropdownMenuItem(
                text = { Text(gender) },
                onClick = {
                    onGenderSelect(gender)
                    expanded = false
                }
            )
        }
    }
}
