package com.example.tp3.data.api

import com.example.tp3.data.model.Post
import com.example.tp3.data.model.User
import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface ApiService {

    // Exercice 1: Récupérer la liste des utilisateurs
    @GET("users")
    fun getUsers(): Call<List<User>>

    // Exercice 2: Envoyer un nouvel article via POST
    @POST("posts")
    fun createPost(@Body post: Post): Call<Post>

    // Exercice 3: Récupérer la liste des articles
    @GET("posts")
    fun getPosts(): Call<List<Post>>

    // Exercice 3: Supprimer un article par son ID via DELETE
    @DELETE("posts/{id}")
    fun deletePost(@Path("id") id: Int): Call<Void>
}
