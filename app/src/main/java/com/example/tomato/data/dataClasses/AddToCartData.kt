package com.example.tomato.data.dataClasses

data class ExtraItem(
    val name: String,
    val price: Int,
    val isMostOrdered: Boolean = false
)

data class BeverageItem(
    val name: String,
    val price: Int,
    val imageRes: Int,
    val isMostOrdered: Boolean = false
)
