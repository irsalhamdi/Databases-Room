package com.irsalhamdi.databasesroom.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.irsalhamdi.databasesroom.DatabasesRoomApplication
import com.irsalhamdi.databasesroom.data.model.Task
import com.irsalhamdi.databasesroom.data.model.TaskList
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

class MainViewModel: ViewModel() {
    private val taskRepository = DatabasesRoomApplication.taskRepository

    fun createTask(title: String, description: String, listId: Int){
        val task = Task(title = title, description = description, list_id = listId)

        viewModelScope.launch {
            taskRepository.insertTask(task)
        }
    }

    fun getTaskList(): Flow<List<TaskList>> {
        return taskRepository.getTaskLists()
    }

    fun addNewTaskList(listName: String?) {
        if (listName == null) return

        viewModelScope.launch {
            taskRepository.createTaskList(listName)
        }

    }
}