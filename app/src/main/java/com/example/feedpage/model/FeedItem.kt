package com.example.feedpage.model

sealed class FeedItem {
    data class Photo(val photo: UnsplashPhoto) : FeedItem()
    data class Video(val id: String, val videoUrl: String) : FeedItem()
}