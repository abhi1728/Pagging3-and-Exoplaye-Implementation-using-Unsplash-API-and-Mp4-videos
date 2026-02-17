package com.example.feedpage.model

import com.google.gson.annotations.SerializedName

data class UnsplashPhoto(
    val id: String,
    val urls: Urls,
    val description: String?,
    @SerializedName("alt_description")
    val altDescription: String?,
    val user: User
)

data class Urls(
    val regular: String
)

data class User(
    val name: String,
    val username: String
)