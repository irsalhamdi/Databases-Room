package com.irsalhamdi.databasesroom

import android.app.Application
import com.irsalhamdi.databasesroom.data.TaskRepository
import com.irsalhamdi.databasesroom.data.database.DatabasesRoom

class DatabasesRoomApplication: Application() {
    companion object {
        lateinit var taskRepository: TaskRepository
    }

    override fun onCreate() {
        super.onCreate()

        val database = DatabasesRoom.getDatabase(this)
        val taskDao = database.getTaskDao()
        val taskListDao = database.getTaskListDao()
        taskRepository = TaskRepository(taskDao, taskListDao)
    }
}
