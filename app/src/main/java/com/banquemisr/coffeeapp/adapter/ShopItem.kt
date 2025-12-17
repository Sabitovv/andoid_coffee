package com.Way.submissionkokas.adapter

data class ShopItem(
    val id: String,
    val name: String,
    val rating: Double,
    val distance: Double,
    val avgPrice: Int,
    val photo: String,
    val locationName: String
)