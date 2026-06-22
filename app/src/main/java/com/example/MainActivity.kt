package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.ViewModelProvider
import com.example.data.AppDatabase
import com.example.data.Repository
import com.example.network.GeminiRepository
import com.example.ui.CompliAIMainAppScreen
import com.example.ui.CompliAIViewModel
import com.example.ui.CompliAIViewModelFactory
import com.example.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge()

    // 1. Initialize databases and API service repos
    val database = AppDatabase.getDatabase(this)
    val geminiRepository = GeminiRepository()
    val repository = Repository(database, geminiRepository)

    // 2. Instantiate state holders with custom factory mapping
    val viewModel = ViewModelProvider(
      this, 
      CompliAIViewModelFactory(repository)
    )[CompliAIViewModel::class.java]

    setContent {
      MyApplicationTheme {
        CompliAIMainAppScreen(viewModel = viewModel)
      }
    }
  }
}

