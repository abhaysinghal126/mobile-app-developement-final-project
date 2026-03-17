package com.example.myapplication

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET

interface QuoteApi {

    @GET("api/random")
    suspend fun getRandomQuote(): List<Quote>
}

object QuoteService {

    private val retrofit = Retrofit.Builder()
        .baseUrl("https://zenquotes.io/")
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    val api: QuoteApi = retrofit.create(QuoteApi::class.java)
}