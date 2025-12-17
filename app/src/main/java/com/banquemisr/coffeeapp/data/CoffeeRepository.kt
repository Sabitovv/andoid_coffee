package com.banquemisr.coffeeapp.data


import com.banquemisr.coffeeapp.adapter.CoffeeItem
import com.banquemisr.coffeeapp.data.api.CoffeeApiService

class CoffeeRepository(private val apiService: CoffeeApiService) {
    suspend fun getRemoteCoffee(): List<CoffeeItem> {
        return apiService.getHotCoffee().map { response ->
            CoffeeItem(
                name = response.title,
                description = response.description,
                photo = response.image,
                price = "$ 4.50"
            )
        }
    }
}