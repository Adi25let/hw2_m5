package com.example.hw2_m5.data.api

import com.example.hw2_m5.data.model.CharacterResponse
import retrofit2.Response
import retrofit2.http.GET


interface CharacterApi {

    @GET("character")
    suspend fun getAllCharacters(): Response<CharacterResponse>
}
