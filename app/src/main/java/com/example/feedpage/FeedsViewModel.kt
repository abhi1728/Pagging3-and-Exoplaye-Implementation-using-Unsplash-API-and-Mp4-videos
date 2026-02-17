package com.example.feedpage

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import com.example.feedpage.model.FeedItem
import com.example.feedpage.model.FeedRepository
import kotlinx.coroutines.flow.Flow

class FeedsViewModel : ViewModel() {

    private val repository = FeedRepository()

    val photos: Flow<PagingData<FeedItem>> = repository.getFeedPhotos().cachedIn(viewModelScope)
}
