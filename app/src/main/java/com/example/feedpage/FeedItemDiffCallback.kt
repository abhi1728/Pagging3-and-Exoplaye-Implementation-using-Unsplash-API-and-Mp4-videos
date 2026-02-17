package com.example.feedpage

import androidx.recyclerview.widget.DiffUtil
import com.example.feedpage.model.FeedItem

class FeedItemDiffCallback : DiffUtil.ItemCallback<FeedItem>() {
    override fun areItemsTheSame(oldItem: FeedItem, newItem: FeedItem): Boolean {
        return (oldItem is FeedItem.Photo && newItem is FeedItem.Photo && oldItem.photo.id == newItem.photo.id) ||
                (oldItem is FeedItem.Video && newItem is FeedItem.Video && oldItem.id == newItem.id)
    }

    override fun areContentsTheSame(oldItem: FeedItem, newItem: FeedItem): Boolean {
        return oldItem == newItem
    }
}
