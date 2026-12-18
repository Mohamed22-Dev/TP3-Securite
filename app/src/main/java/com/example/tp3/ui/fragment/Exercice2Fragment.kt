package com.example.tp3.ui.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.tp3.data.api.RetrofitInstance
import com.example.tp3.data.model.Post
import com.example.tp3.databinding.FragmentExercice2Binding
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class Exercice2Fragment : Fragment() {

    private var _binding: FragmentExercice2Binding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentExercice2Binding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnSubmitPost.setOnClickListener {
            submitPost()
        }
    }

    private fun submitPost() {
        val title = binding.etTitle.text?.toString()?.trim() ?: ""
        val body = binding.etBody.text?.toString()?.trim() ?: ""
        val userIdString = binding.etUserId.text?.toString()?.trim() ?: "1"

        if (title.isEmpty()) {
            binding.tilTitle.error = "Veuillez saisir un titre"
            return
        } else {
            binding.tilTitle.error = null
        }

        if (body.isEmpty()) {
            binding.tilBody.error = "Veuillez saisir un contenu"
            return
        } else {
            binding.tilBody.error = null
        }

        val userId = userIdString.toIntOrNull() ?: 1

        val newPost = Post(
            title = title,
            body = body,
            userId = userId
        )

        sendPostToApi(newPost)
    }

    private fun sendPostToApi(post: Post) {
        showLoading(true)

        RetrofitInstance.api.createPost(post).enqueue(object : Callback<Post> {
            override fun onResponse(call: Call<Post>, response: Response<Post>) {
                showLoading(false)
                if (response.isSuccessful && response.body() != null) {
                    val createdPost = response.body()!!
                    val successMsg = "Article créé avec succès ! (ID: ${createdPost.id})"
                    Toast.makeText(requireContext(), successMsg, Toast.LENGTH_LONG).show()

                    binding.cardResponse.visibility = View.VISIBLE
                    binding.tvResponseContent.text = """
                        Id: ${createdPost.id}
                        UserId: ${createdPost.userId}
                        Titre: ${createdPost.title}
                        Contenu: ${createdPost.body}
                    """.trimIndent()

                    // Optionally clear fields
                    binding.etTitle.text?.clear()
                    binding.etBody.text?.clear()
                } else {
                    val errorMsg = "Échec de la création : code ${response.code()}"
                    Toast.makeText(requireContext(), errorMsg, Toast.LENGTH_LONG).show()
                }
            }

            override fun onFailure(call: Call<Post>, t: Throwable) {
                showLoading(false)
                val errorMsg = "Erreur réseau : ${t.localizedMessage}"
                Toast.makeText(requireContext(), errorMsg, Toast.LENGTH_LONG).show()
            }
        })
    }

    private fun showLoading(isLoading: Boolean) {
        binding.progressBar.visibility = if (isLoading) View.VISIBLE else View.GONE
        binding.btnSubmitPost.isEnabled = !isLoading
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
