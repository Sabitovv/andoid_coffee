package com.banquemisr.coffeeapp.adapter

data class ShopItem(
    val id: String,
    val name: String,
    val rating: Double,
    val distance: Double,
    val avgPrice: Int,
    val imageBase64: String,
    val locationName: String
)