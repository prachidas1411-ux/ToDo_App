package com.example.prachi_das

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.prachi_das.data.TodoDatabase
import com.example.prachi_das.repository.TodoRepository
import com.example.prachi_das.ui.TodoScreen
import com.example.prachi_das.ui.theme.Prachi_dasTheme
import com.example.prachi_das.viewmodel.TodoViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        
        val database = TodoDatabase.getInstance(this)
        val repository = TodoRepository(database.todoDao())
        
        setContent {
            Prachi_dasTheme {
                val viewModel: TodoViewModel = viewModel(
                    factory = object : androidx.lifecycle.ViewModelProvider.Factory {
                        override fun <T : androidx.lifecycle.ViewModel> create(modelClass: Class<T>): T {
                            @Suppress("UNCHECKED_CAST")
                            return TodoViewModel(repository) as T
                        }
                    }
                )
                TodoScreen(
                    viewModel = viewModel,
                    modifier = Modifier.fillMaxSize()
                )
            }
        }
    }
}