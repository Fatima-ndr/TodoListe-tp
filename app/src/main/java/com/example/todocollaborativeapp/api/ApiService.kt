package com.example.todocollaborativeapp.api

import com.example.todocollaborativeapp.model.Task
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path
import retrofit2.http.Query

interface ApiService {

    // GET toutes les tâches
    @GET("tasks")
    suspend fun getTasks(): Response<List<Task>>

    // GET tâches par utilisateur
    @GET("tasks")
    suspend fun getTasksByUser(@Query("assignedTo") user: String): Response<List<Task>>

    // GET tâche par ID
    @GET("tasks/{id}")
    suspend fun getTaskById(@Path("id") id: Int): Response<Task>

    // POST nouvelle tâche
    @POST("tasks")
    suspend fun addTask(@Body task: Task): Response<Task>

    // PUT mettre à jour tâche
    @PUT("tasks/{id}")
    suspend fun updateTask(@Path("id") id: Int, @Body task: Task): Response<Task>

    // DELETE supprimer tâche
    @DELETE("tasks/{id}")
    suspend fun deleteTask(@Path("id") id: Int): Response<Unit>
}