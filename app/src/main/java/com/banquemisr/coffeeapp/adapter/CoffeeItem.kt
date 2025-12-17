package com.banquemisr.coffeeapp.adapter

import android.os.Parcelable
import kotlinx.parcelize.Parcelize


@Parcelize
data class CoffeeItem(
    val name: String,
    val description: String,
    val photo: String,
    val price: String
) : Parcelable