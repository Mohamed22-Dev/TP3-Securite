package com.example.tp3.ui.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.tp3.data.model.Post
import com.example.tp3.databinding.ItemPostBinding

class PostAdapter(
    private var posts: MutableList<Post> = mutableListOf(),
    private val onDeleteClick: (post: Post, position: Int) -> Unit
) : RecyclerView.Adapter<PostAdapter.PostViewHolder>() {

    class PostViewHolder(val binding: ItemPostBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PostViewHolder {
        val binding = ItemPostBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return PostViewHolder(binding)
    }

    override fun onBindViewHolder(holder: PostViewHolder, position: Int) {
        val post = posts[position]
        with(holder.binding) {
            tvPostId.text = "Article #${post.id ?: "-"}"
            tvPostTitle.text = post.title
            tvPostBody.text = post.body

            btnDeletePost.setOnClickListener {
                onDeleteClick(post, holder.bindingAdapterPosition)
            }
        }
    }

    override fun getItemCount(): Int = posts.size

    fun setPosts(newPosts: List<Post>) {
        posts.clear()
        posts.addAll(newPosts)
        notifyDataSetChanged()
    }

    fun removeAt(position: Int) {
        if (position in 0 until posts.size) {
            posts.removeAt(position)
            notifyItemRemoved(position)
            notifyItemRangeChanged(position, posts.size - position)
        }
    }
}
