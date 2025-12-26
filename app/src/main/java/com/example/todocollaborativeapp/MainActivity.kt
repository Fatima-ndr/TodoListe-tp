package com.example.todocollaborativeapp

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.todocollaborativeapp.api.RetrofitClient
import com.example.todocollaborativeapp.databinding.ActivityMainBinding
import com.example.todocollaborativeapp.model.Task
import com.example.todocollaborativeapp.ui.adapter.TaskAdapter
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var taskAdapter: TaskAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // 1. Initialiser ViewBinding
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // 2. Afficher un Toast de confirmation
        Toast.makeText(this, "✨ Bienvenue dans TaskFlow Pro ! ✨", Toast.LENGTH_SHORT).show()

        // 3. Configurer le RecyclerView
        setupRecyclerView()

        // 4. Charger les données depuis l'API
        loadTasksFromApi()
    }

    private fun setupRecyclerView() {
        // Initialiser l'adapter
        taskAdapter = TaskAdapter()

        // Configurer le RecyclerView
        binding.rvTasks.layoutManager = LinearLayoutManager(this)
        binding.rvTasks.adapter = taskAdapter
    }

    private fun loadTasksFromApi() {
        lifecycleScope.launch {
            try {
                val response = RetrofitClient.apiService.getTasks()
                if (response.isSuccessful) {
                    val tasks = response.body() ?: emptyList()
                    taskAdapter.updateTasks(tasks)
                    Toast.makeText(
                        this@MainActivity,
                        "${tasks.size} tâche(s) chargée(s)",
                        Toast.LENGTH_SHORT
                    ).show()
                } else {
                    Toast.makeText(
                        this@MainActivity,
                        "Erreur lors du chargement: ${response.code()}",
                        Toast.LENGTH_LONG
                    ).show()
                    // En cas d'erreur, charger des données de test par défaut
                    loadTestData()
                }
            } catch (e: Exception) {
                Toast.makeText(
                    this@MainActivity,
                    "Erreur réseau: ${e.message}",
                    Toast.LENGTH_LONG
                ).show()
                // En cas d'erreur réseau, charger des données de test par défaut
                loadTestData()
            }
        }
    }

    private fun loadTestData() {
        // Données de test (fallback en cas d'erreur réseau)
        val testTasks = listOf(
            Task(1, "Préparer réunion d’équipe", false, "Yasser"),
            Task(2, "Terminer le rapport de stage", false, "Fatima"),
            Task(3, "Organiser la présentation", true, "tarek"),
            Task(4, "Répondre aux emails", false, "lea"),
            Task(5, "Appeler le client", true, "Amine")
        )

        // Mettre à jour l'adapter
        taskAdapter.updateTasks(testTasks)
    }
}