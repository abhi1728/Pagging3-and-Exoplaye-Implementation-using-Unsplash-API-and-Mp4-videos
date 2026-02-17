package com.example.feedpage.model

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.example.feedpage.BuildConfig
import retrofit2.HttpException
import java.io.IOException

private const val UNSPLASH_STARTING_PAGE_INDEX = 1

class UnsplashPagingSource(
    private val unsplashApi: UnsplashApi
) : PagingSource<Int, FeedItem>() {


    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, FeedItem>{
        val page = params.key ?: UNSPLASH_STARTING_PAGE_INDEX
        return try {

            val photos= unsplashApi.getPhotos(page, params.loadSize, BuildConfig.UNSPLASH_ACCESS_KEY)
            // Explicitly declare the type as MutableList<FeedItem>
            val feedItems: MutableList<FeedItem> = photos.map {
                FeedItem.Photo(it)
            }.toMutableList()

            if (page == 1) {
                feedItems.add(
                    3,
                    FeedItem.Video(
                        id = "video_1",
                        videoUrl = "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/BigBuckBunny.mp4"
                    )
                )
                feedItems.add(
                    8,
                    FeedItem.Video(
                        id = "video_2",
                        videoUrl = "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/Sintel.mp4"
                    )
                )
            }
            LoadResult.Page(
                data = feedItems,
                prevKey = if (page == UNSPLASH_STARTING_PAGE_INDEX) null else page - 1,
                nextKey = if (photos.isEmpty()) null else page + 1
            )


        } catch (exception: IOException) {
            LoadResult.Error(exception)
        } catch (exception: HttpException) {
            LoadResult.Error(exception)
        }
    }

    override fun getRefreshKey(state: PagingState<Int, FeedItem>): Int? {
        return state.anchorPosition?.let { anchorPosition ->
            state.closestPageToPosition(anchorPosition)?.prevKey?.plus(1)
                ?: state.closestPageToPosition(anchorPosition)?.nextKey?.minus(1)
        }
    }
}
