package com.fit2081.assignment1kohkianwai34154965.data.nutricoach

import com.fit2081.assignment1kohkianwai34154965.data.network.APIService
import com.fit2081.assignment1kohkianwai34154965.data.network.ResponseModel

class FruitsRepository {

    private val apiService = APIService.create()

    // Use an if-statement to check the response and whether it is successful
    suspend fun getFruitInfo(fruitName: String): ResponseModel? {
        val response = apiService.getFruitInfo(fruitName.lowercase())
        return if(response.isSuccessful){
            response.body()
        } else {
            null
        }
    }
}