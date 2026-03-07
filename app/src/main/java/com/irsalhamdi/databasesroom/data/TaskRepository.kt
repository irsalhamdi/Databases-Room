package com.irsalhamdi.databasesroom.data

import com.irsalhamdi.databasesroom.data.database.TaskDao
import com.irsalhamdi.databasesroom.data.database.TaskListDao
import com.irsalhamdi.databasesroom.data.model.Task
import com.irsalhamdi.databasesroom.data.model.TaskList
import kotlinx.coroutines.flow.Flow

class TaskRepository(private val taskDao: TaskDao, private val taskListDao: TaskListDao)  {
    suspend fun insertTask(task: Task) {
        taskDao.insert(task)
    }

    fun getAllTasks(taskListId: Int): Flow<List<Task>> {
        return taskDao.getAll(taskListId)
    }

    fun getStarredTask(): Flow<List<Task>> {
        return taskDao.getStarredTask()
    }

    suspend fun updateTask(task: Task) {
        taskDao.update(task)
    }

    suspend fun deleteTask(task: Task) {
        taskDao.delete(task)
    }

    fun getTaskLists(): Flow<List<TaskList>> {
        return taskListDao.getAllTaskList()
    }

    suspend fun createTaskList(listName: String) {
        val taskList = TaskList(name = listName)
        taskListDao.createTaskList(taskList)

    }
}