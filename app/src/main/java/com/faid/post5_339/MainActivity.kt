package com.faid.post5_339

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.faid.post5_339.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity(), EditPostFragmentListener {
    private lateinit var binding: ActivityMainBinding
    private lateinit var postAdapter: FeedAdapter
    private lateinit var storyAdapter: StoryAdapter
    private val postList = mutableListOf<Feed>()

    private val addPostLauncher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
        if (result.resultCode == RESULT_OK && result.data != null) {
            val nama = result.data!!.getStringExtra("nama") ?: ""
            val caption = result.data!!.getStringExtra("caption") ?: ""
            val imageUriString = result.data!!.getStringExtra("imageUri")
            val imageUri = imageUriString?.let { Uri.parse(it) }

            val newFeed = Feed(
                profileImageResId = R.drawable.profile1,
                username = nama,
                caption = caption,
                imageUri = imageUri
            )

            postList.add(0, newFeed)
            postAdapter.notifyItemInserted(0)
            binding.postRecyclerView.scrollToPosition(0)
            Toast.makeText(this, "Feed baru ditambahkan!", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val storyList = listOf(
            Story(R.drawable.profile1, "zayn_maliky"),
            Story(R.drawable.profile2, "ellie_rae"),
            Story(R.drawable.profile3, "miko_chan"),
            Story(R.drawable.profile4, "sunnyvale_99"),
            Story(R.drawable.profile5, "kairo.dev"),
            Story(R.drawable.profile6, "luna_peach"),
            Story(R.drawable.profile7, "vyn_cobalt")
        )

        storyAdapter = StoryAdapter(storyList)
        binding.storyRecyclerView.layoutManager = LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        binding.storyRecyclerView.adapter = storyAdapter

        postList.addAll(
            listOf(
                Feed(R.drawable.profile1, "zayn_maliky", "Langit sore hari ini beneran cantik banget ✨", R.drawable.post1),
                Feed(R.drawable.profile2, "ellie_rae", "Cuma pengen rebahan tapi tugas numpuk 😭☕", R.drawable.profile3),
                Feed(R.drawable.profile6, "miko_chan", "Waktu berjalan cepat banget, baru sadar udah Desember", R.drawable.post2),
                Feed(R.drawable.profile1, "sunnyvale_99", "Mood hari ini: dengerin lagu sambil mikir yang nggak-nggak penting 😂", R.drawable.profile2),
                Feed(R.drawable.profile2, "kairo.dev", "Baru nyoba resep baru, dan surprisingly enak banget! 🍝🔥", R.drawable.profile3),
                Feed(R.drawable.profile3, "luna_peach", "Pengen liburan tapi saldo berkata lain 💸😂", R.drawable.post3)
            )
        )

        postAdapter = FeedAdapter(postList, supportFragmentManager)
        binding.postRecyclerView.layoutManager = LinearLayoutManager(this)
        binding.postRecyclerView.adapter = postAdapter

        binding.btnAddPost.setOnClickListener {
            val intent = Intent(this, AddPostActivity::class.java)
            addPostLauncher.launch(intent)
        }
    }

    override fun onPostEdited(position: Int, updatedUsername: String, updatedCaption: String, updatedImageResId: Int?) {
        postAdapter.updatePost(position, updatedUsername, updatedCaption, updatedImageResId)
        Toast.makeText(this, "Post berhasil diperbarui!", Toast.LENGTH_SHORT).show()
    }
}
