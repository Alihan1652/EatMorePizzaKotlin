package com.example.eatmorepizzakotlin

data class FoodModel(
    val name: String,
    val price: String,
    val image: Int,
    var isSelected: Boolean = false
)