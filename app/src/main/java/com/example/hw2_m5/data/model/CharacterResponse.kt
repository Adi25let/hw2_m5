package com.example.hw2_m5.data.model

import com.google.gson.annotations.SerializedName


data class CharacterResponse(
    @SerializedName("info")
    val info: InfoDto,
    @SerializedName("results")
    val results: List<CharacterDto>
)

=
data class InfoDto(
    @SerializedName("count")
    val count: Int,
    @SerializedName("pages")
    val pages: Int,
    @SerializedName("next")
    val next: String?,
    @SerializedName("prev")
    val prev: String?
)

fun CharacterResponse.toDomain(): List<com.example.hw2_m5.domain.model.Character> {
    return this.results.map { it.toDomain() }
}
