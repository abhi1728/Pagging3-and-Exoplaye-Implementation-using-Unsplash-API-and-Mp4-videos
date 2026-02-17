package com.example.feedpage.model

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import kotlinx.coroutines.flow.Flow

class FeedRepository {

    fun getFeedPhotos(): Flow<PagingData<FeedItem>> {
        return Pager(
            config = PagingConfig(
                pageSize = 5,
                enablePlaceholders = false
            ),
            pagingSourceFactory = { UnsplashPagingSource(RetrofitInstance.api) }
        ).flow
    }
}