package com.Way.submissionkokas.data.api

import com.Way.submissionkokas.data.model.CoffeeResponse
import retrofit2.http.GET

interface CoffeeApiService {
    @GET("hot")
    suspend fun getHotCoffee(): List<CoffeeResponse>
}