package com.example.hw2_m5.data.model

import com.example.hw2_m5.domain.model.Character
import com.google.gson.annotations.SerializedName

data class CharacterDto(
    @SerializedName("id")
    val id: Int,
    @SerializedName("name")
    val name: String,
    @SerializedName("status")
    val status: String,
    @SerializedName("species")
    val species: String,
    @SerializedName("type")
    val type: String?,
    @SerializedName("gender")
    val gender: String,
    @SerializedName("origin")
    val origin: LocationDto,
    @SerializedName("location")
    val location: LocationDto,
    @SerializedName("image")
    val image: String,
    @SerializedName("episode")
    val episodeUrls: List<String>
)

data class LocationDto(
    @SerializedName("name")
    val name: String,
    @SerializedName("url")
    val url: String
)


fun CharacterDto.toDomain(): Character {

    val firstEpisodeName = this.episodeUrls.firstOrNull()?.let { url ->
        "Episode ${url.substringAfterLast("/")}"
    } ?: "Unknown Episode"

    return Character(
        id = this.id,
        name = this.name,
        status = this.status,
        species = this.species,
        imageUrl = this.image,
        lastLocation = this.location.name,
        firstEpisode = firstEpisodeName
    )
}
