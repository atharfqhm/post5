package com.athar.post5

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class PostAdapter(private val postList: List<Post>) :
    RecyclerView.Adapter<PostAdapter.PostViewHolder>() {

    class PostViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imgProfile: ImageView = itemView.findViewById(R.id.imgProfile)
        val txtUsername: TextView = itemView.findViewById(R.id.txtUsername)
        val imgPost: ImageView = itemView.findViewById(R.id.imgPost)
        val txtCaption: TextView = itemView.findViewById(R.id.txtCaption)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PostViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_post, parent, false)
        return PostViewHolder(view)
    }

    override fun onBindViewHolder(holder: PostViewHolder, position: Int) {
        val post = postList[position]
        holder.txtUsername.text = post.username
        holder.txtCaption.text = post.caption
        holder.imgProfile.setImageResource(post.profileImage)
        holder.imgPost.setImageResource(post.postImage)
    }

    override fun getItemCount(): Int = postList.size
}

