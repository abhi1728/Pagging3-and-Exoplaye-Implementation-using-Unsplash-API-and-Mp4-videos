package com.example.feedpage

import android.net.Uri
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.media3.common.MediaItem
import androidx.paging.PagingDataAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.feedpage.databinding.ItemFeedBinding
import com.example.feedpage.databinding.ItemVideoBinding
import com.example.feedpage.model.FeedItem

private const val ITEM_TYPE_PHOTO = 0
private const val ITEM_TYPE_VIDEO = 1

class FeedAdapter : PagingDataAdapter<FeedItem, RecyclerView.ViewHolder>(FeedItemDiffCallback()) {

    class PhotoViewHolder(private val binding: ItemFeedBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(photo: FeedItem.Photo) {
            binding.username.text = photo.photo.user.name
            binding.posttitle.text = photo.photo.description ?: photo.photo.altDescription ?: ""

            Glide.with(itemView.context)
                .load(photo.photo.urls.regular)
                .into(binding.imageView)
        }
    }

    class VideoViewHolder(private val binding: ItemVideoBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(item: FeedItem.Video) {
            binding.playerView.player = PlayerManager.player
            PlayerManager.player.setMediaItem(
                MediaItem.fromUri(item.videoUrl)
            )
        }
    }

    override fun getItemViewType(position: Int): Int {
        return when (getItem(position)) {
            is FeedItem.Photo -> ITEM_TYPE_PHOTO
            is FeedItem.Video -> ITEM_TYPE_VIDEO
            null -> throw IllegalStateException("Unknown view type at position $position")
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        return when (viewType) {
            ITEM_TYPE_PHOTO -> {
                val binding = ItemFeedBinding.inflate(
                    LayoutInflater.from(parent.context), parent, false
                )
                PhotoViewHolder(binding)
            }
            ITEM_TYPE_VIDEO -> {
                val binding = ItemVideoBinding.inflate(
                    LayoutInflater.from(parent.context), parent, false
                )
                VideoViewHolder(binding)
            }
            else -> throw IllegalArgumentException("Invalid view type")
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        getItem(position)?.let {
            when (it) {
                is FeedItem.Photo -> (holder as PhotoViewHolder).bind(it)
                is FeedItem.Video -> (holder as VideoViewHolder).bind(it)
            }
        }
    }

    override fun onViewAttachedToWindow(holder: RecyclerView.ViewHolder) {
        super.onViewAttachedToWindow(holder)
        if (holder is VideoViewHolder) {
            PlayerManager.player.prepare()
            PlayerManager.player.play()
        }
    }

    override fun onViewDetachedFromWindow(holder: RecyclerView.ViewHolder) {
        super.onViewDetachedFromWindow(holder)
        if (holder is VideoViewHolder) {
            PlayerManager.player.stop()
        }
    }
}