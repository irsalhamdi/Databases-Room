package com.irsalhamdi.databasesroom.data.database

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.irsalhamdi.databasesroom.data.model.Task
import kotlinx.coroutines.flow.Flow

@Dao
interface TaskDao {
    @Update
    suspend fun update(task: Task)
    @Delete
    suspend fun delete(task: Task)
    @Insert
    suspend fun insert(task: Task)
    @Query("SELECT * FROM tasks WHERE tasks.list_id = :taskListId")
    fun getAll(taskListId: Int): Flow<List<Task>>
    @Query("SELECT * FROM tasks WHERE tasks.is_starred = 1")
    fun getStarredTask(): Flow<List<Task>>

    @Query("SELECT * FROM tasks WHERE task_id = :taskId")
    suspend fun getTaskById(taskId: Int): Task
}