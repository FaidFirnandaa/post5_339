package com.faid.post5_339

import android.content.Context
import android.view.LayoutInflater
import android.view.Menu
import android.view.View
import android.view.ViewGroup
import android.widget.PopupMenu
import android.widget.Toast
import androidx.fragment.app.FragmentManager
import androidx.recyclerview.widget.RecyclerView
import com.faid.post5_339.databinding.ItemFeedBinding

class FeedAdapter(
    private val postList: MutableList<Feed>,
    private val fragmentManager: FragmentManager
) : RecyclerView.Adapter<FeedAdapter.PostViewHolder>() {

    inner class PostViewHolder(val binding: ItemFeedBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PostViewHolder {
        val binding = ItemFeedBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return PostViewHolder(binding)
    }

    override fun onBindViewHolder(holder: PostViewHolder, position: Int) {
        val post = postList[position]
        with(holder.binding) {
            profileImage.setImageResource(post.profileImageResId)
            username.text = post.username
            caption.text = post.caption

            when {
                post.imageUri != null -> postImage.setImageURI(post.imageUri)
                post.imageResId != null -> postImage.setImageResource(post.imageResId)
                else -> postImage.setImageResource(R.drawable.ic_image_placeholder)
            }

            btnMenu.setOnClickListener { view ->
                showPopupMenu(view, position)
            }
        }
    }

    override fun getItemCount() = postList.size

    private fun showPopupMenu(view: View, position: Int) {
        val context = view.context
        val popup = PopupMenu(context, view)
        popup.menu.add(Menu.NONE, 1, 1, "Edit Feed")
        popup.menu.add(Menu.NONE, 2, 2, "Delete Feed")

        popup.setOnMenuItemClickListener { menuItem ->
            when (menuItem.itemId) {
                1 -> {
                    val currentPost = postList[position]
                    val dialog = EditPostFragment.newInstance(
                        position,
                        currentPost.profileImageResId,
                        currentPost.username,
                        currentPost.caption,
                        currentPost.imageResId,
                        currentPost.imageUri?.toString()
                    )
                    dialog.show(fragmentManager, EditPostFragment.TAG)
                    true
                }
                2 -> {
                    deletePost(position, context)
                    true
                }
                else -> false
            }
        }
        popup.show()
    }

    private fun deletePost(position: Int, context: Context) {
        if (position in postList.indices) {
            val deletedUser = postList[position].username
            postList.removeAt(position)
            notifyItemRemoved(position)
            Toast.makeText(context, "Post dari @$deletedUser dihapus!", Toast.LENGTH_SHORT).show()
        }
    }

    fun updatePost(position: Int, updatedUsername: String, updatedCaption: String, updatedImageResId: Int?) {
        if (position in postList.indices) {
            val originalPost = postList[position]
            postList[position] = originalPost.copy(
                username = updatedUsername,
                caption = updatedCaption,
                imageResId = updatedImageResId ?: originalPost.imageResId,
                imageUri = originalPost.imageUri
            )
            notifyItemChanged(position)
        }
    }
}
