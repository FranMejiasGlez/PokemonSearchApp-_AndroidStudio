package com.example.pokemonsearchapp.network

import com.example.pokemonsearchapp.model.Pokemon
import retrofit2.http.GET
import retrofit2.http.Path

interface PokeApiService {
    
    @GET("pokemon/{name}")
    suspend fun getPokemon(@Path("name") name: String): Pokemon
}
