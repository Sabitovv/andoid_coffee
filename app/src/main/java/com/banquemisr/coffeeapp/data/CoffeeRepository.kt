package com.Way.submissionkokas.data

import com.Way.submissionkokas.adapter.CoffeeItem
import com.Way.submissionkokas.data.api.CoffeeApiService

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