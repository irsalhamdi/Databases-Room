package com.irsalhamdi.databasesroom.data.database

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.irsalhamdi.databasesroom.data.model.TaskList
import kotlinx.coroutines.flow.Flow

@Dao
interface TaskListDao {
    @Update
    suspend fun updateTaskList(task: TaskList)
    @Delete
    suspend fun deleteTaskList(task: TaskList)
    @Insert
    suspend fun createTaskList(list: TaskList)
    @Query("SELECT * FROM task_lists")
    fun getAllTaskList(): Flow<List<TaskList>>
}