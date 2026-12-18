package com.example.tp3.ui.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.tp3.data.api.RetrofitInstance
import com.example.tp3.data.model.Post
import com.example.tp3.databinding.FragmentExercice3Binding
import com.example.tp3.ui.adapter.PostAdapter
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class Exercice3Fragment : Fragment() {

    private var _binding: FragmentExercice3Binding? = null
    private val binding get() = _binding!!

    private lateinit var postAdapter: PostAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentExercice3Binding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerView()
        setupListeners()
        loadPosts()
    }

    private fun setupRecyclerView() {
        postAdapter = PostAdapter(onDeleteClick = { post, position ->
            deletePost(post, position)
        })

        binding.recyclerViewPosts.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = postAdapter
        }
    }

    private fun setupListeners() {
        binding.swipeRefreshLayout.setOnRefreshListener {
            loadPosts()
        }

        binding.btnRetry.setOnClickListener {
            loadPosts()
        }
    }

    private fun loadPosts() {
        showLoading()

        RetrofitInstance.api.getPosts().enqueue(object : Callback<List<Post>> {
            override fun onResponse(
                call: Call<List<Post>>,
                response: Response<List<Post>>
            ) {
                binding.swipeRefreshLayout.isRefreshing = false
                if (response.isSuccessful && response.body() != null) {
                    val posts = response.body()!!
                    postAdapter.setPosts(posts)
                    showSuccess()
                } else {
                    showError("Erreur serveur : ${response.code()}")
                }
            }

            override fun onFailure(call: Call<List<Post>>, t: Throwable) {
                binding.swipeRefreshLayout.isRefreshing = false
                showError("Échec de la connexion : ${t.localizedMessage}")
            }
        })
    }

    private fun deletePost(post: Post, position: Int) {
        val postId = post.id ?: return

        Toast.makeText(requireContext(), "Suppression de l'article #$postId...", Toast.LENGTH_SHORT).show()

        RetrofitInstance.api.deletePost(postId).enqueue(object : Callback<Void> {
            override fun onResponse(call: Call<Void>, response: Response<Void>) {
                if (response.isSuccessful) {
                    postAdapter.removeAt(position)
                    Toast.makeText(
                        requireContext(),
                        "Article #$postId supprimé avec succès !",
                        Toast.LENGTH_SHORT
                    ).show()
                } else {
                    Toast.makeText(
                        requireContext(),
                        "Échec de la suppression (Code: ${response.code()})",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }

            override fun onFailure(call: Call<Void>, t: Throwable) {
                Toast.makeText(
                    requireContext(),
                    "Erreur réseau lors de la suppression : ${t.localizedMessage}",
                    Toast.LENGTH_SHORT
                ).show()
            }
        })
    }

    private fun showLoading() {
        if (!binding.swipeRefreshLayout.isRefreshing) {
            binding.progressBar.visibility = View.VISIBLE
        }
        binding.layoutError.visibility = View.GONE
    }

    private fun showSuccess() {
        binding.progressBar.visibility = View.GONE
        binding.layoutError.visibility = View.GONE
        binding.recyclerViewPosts.visibility = View.VISIBLE
    }

    private fun showError(message: String) {
        binding.progressBar.visibility = View.GONE
        binding.recyclerViewPosts.visibility = View.GONE
        binding.layoutError.visibility = View.VISIBLE
        binding.tvErrorMessage.text = message
        Toast.makeText(requireContext(), message, Toast.LENGTH_SHORT).show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
