package com.example.prachi_das.repository

import com.example.prachi_das.data.TodoDao
import com.example.prachi_das.data.TodoEntity
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext

class TodoRepository(private val todoDao: TodoDao) {
    fun getAllTodos(): Flow<List<TodoEntity>> = todoDao.getAllTodos()

    suspend fun insertTodo(task: String) {
        withContext(Dispatchers.IO) {
            val todo = TodoEntity(task = task.trim())
            todoDao.insertTodo(todo)
        }
    }

    suspend fun updateTodo(todo: TodoEntity) {
        withContext(Dispatchers.IO) {
            todoDao.updateTodo(todo)
        }
    }

    suspend fun deleteTodo(todo: TodoEntity) {
        withContext(Dispatchers.IO) {
            todoDao.deleteTodo(todo)
        }
    }
}
