package com.athar.post5

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Story RecyclerView
        val recyclerStories = findViewById<RecyclerView>(R.id.recyclerStories)
        recyclerStories.layoutManager =
            LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)

        val storyList = listOf(
            Story("bahlil", R.drawable.profile1),
            Story("luhut", R.drawable.profile2),
            Story("jokowi", R.drawable.profile3),
            Story("coki", R.drawable.profile4),
            Story("wancoy", R.drawable.profile5)
        )
        recyclerStories.adapter = StoryAdapter(storyList)

        // Post RecyclerView
        val recyclerPosts = findViewById<RecyclerView>(R.id.recyclerPosts)
        recyclerPosts.layoutManager = LinearLayoutManager(this)

        val postList = listOf(
            Post("bahlil", R.drawable.profile1, R.drawable.post1, "nongki w/ sohib"),
            Post("luhut", R.drawable.profile2, R.drawable.post2, "ngengg.. ngengg.."),
            Post("jokowi", R.drawable.profile3, R.drawable.post3, "felling cute rn xixixi")
        )
        recyclerPosts.adapter = PostAdapter(postList)
    }
}
