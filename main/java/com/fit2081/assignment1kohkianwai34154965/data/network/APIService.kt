package com.fit2081.assignment1kohkianwai34154965.data.network


import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface APIService {

    @GET("api/fruit/{name}")
    suspend fun getFruitInfo(@Path("name") fruitName: String): Response<ResponseModel>

    companion object{

        var BASE_URL = "https://www.fruityvice.com/"

        fun create(): APIService{
            val retrofit = Retrofit.Builder()
                .addConverterFactory(GsonConverterFactory.create())
                .baseUrl(BASE_URL)
                .build()
            return retrofit.create(APIService::class.java)
        }
    }
}