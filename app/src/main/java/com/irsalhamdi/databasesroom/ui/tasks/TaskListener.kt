package com.irsalhamdi.databasesroom.ui.tasks

import com.irsalhamdi.databasesroom.data.Task

interface TaskListener {
    fun onTaskUpdated(task: Task)
}