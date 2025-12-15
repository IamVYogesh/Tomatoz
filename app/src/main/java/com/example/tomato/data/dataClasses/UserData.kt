package com.example.tomato.data.dataClasses

data class User(
    val documentId : String? = "",
    val nickName: String? = "",
    val mobileNumber: String?  = "",
    val email: String ="",
    val password: String? = "" ,
    val profilePic : String? = "",
    val dob : String? = "",
    val gender : String? = "",
    val anniversary : String? = ""
)