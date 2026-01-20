package com.example.storyapp.data.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.storyapp.R
import com.example.storyapp.data.retrofit.response.ListStoryItem
import com.example.storyapp.databinding.ItemStoryBinding

class StoryAdapter(
    private val storiesList: List<ListStoryItem>,
    private val listener: OnAdapterListener
) : RecyclerView.Adapter<StoryAdapter.ViewHolder>() {

    class ViewHolder(val binding: ItemStoryBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemStoryBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = storiesList[position]
        holder.binding.tvName.text = item.name
        Glide.with(holder.itemView.context)
            .load(item.photoUrl)
            .error(R.drawable.ic_launcher_background)
            .into(holder.binding.ivStory)

        holder.itemView.setOnClickListener {
            listener.onClick(item)
        }
    }

    override fun getItemCount(): Int {
        return storiesList.size
    }

    interface OnAdapterListener {
        fun onClick(story: ListStoryItem)
    }
}