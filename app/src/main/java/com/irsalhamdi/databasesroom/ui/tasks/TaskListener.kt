package com.irsalhamdi.databasesroom.ui.tasks

import com.irsalhamdi.databasesroom.data.model.Task

interface TaskListener {
    fun onTaskUpdated(task: Task)
    fun onTaskDeleted(task: Task)
}