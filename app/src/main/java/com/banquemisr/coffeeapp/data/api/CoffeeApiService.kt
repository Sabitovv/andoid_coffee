package com.banquemisr.coffeeapp.data.api
import com.banquemisr.coffeeapp.data.model.CoffeeResponse
import retrofit2.http.GET

interface CoffeeApiService {
    @GET("hot")
    suspend fun getHotCoffee(): List<CoffeeResponse>
}