package com.irsalhamdi.databasesroom.ui.tasks

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.irsalhamdi.databasesroom.DatabasesRoomApplication
import com.irsalhamdi.databasesroom.data.model.Task
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

class TaskViewModel: ViewModel() {
    private val repository = DatabasesRoomApplication.taskRepository
    fun fetchTasks(taskListId: Int): Flow<List<Task>> {
        return repository.getAllTasks(taskListId)
    }

    fun updateTask(task: Task) {
        viewModelScope.launch {
            repository.updateTask(task)
        }
    }

    fun deleteTask(task: Task) {
        viewModelScope.launch {
            repository.deleteTask(task)
        }
    }
}