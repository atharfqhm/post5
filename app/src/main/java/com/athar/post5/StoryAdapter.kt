package com.athar.post5

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class StoryAdapter(private val storyList: List<Story>) :
    RecyclerView.Adapter<StoryAdapter.StoryViewHolder>() {

    class StoryViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imgProfileStory: ImageView = itemView.findViewById(R.id.imgProfileStory)
        val txtUsernameStory: TextView = itemView.findViewById(R.id.txtUsernameStory)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): StoryViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_story, parent, false)
        return StoryViewHolder(view)
    }

    override fun onBindViewHolder(holder: StoryViewHolder, position: Int) {
        val story = storyList[position]
        holder.txtUsernameStory.text = story.username
        holder.imgProfileStory.setImageResource(story.profileImage)
    }

    override fun getItemCount(): Int = storyList.size
}
