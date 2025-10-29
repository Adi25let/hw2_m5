package com.example.hw2_m5.domain.model

data class Character(
    val id: Int,
    val name: String,
    val status: String,
    val species: String,
    val type: String,
    val gender: String,
    val origin: Location,
    val location: Location,
    val image: String,
    val episode: List<String>,
    val imageUrl: String,
    val lastLocation: String,
    val firstEpisode: String
)

data class Location(
    val name: String,
    val url: String
)