package com.irsalhamdi.databasesroom.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update

@Dao
interface TaskDao {
    @Update
    fun update(task: Task)

    @Delete
    fun delete(task: Task)

    @Insert
    fun insert(task: Task)

    @Query("SELECT * FROM tasks")
    fun getAll(): List<Task>

    @Query("SELECT * FROM tasks WHERE task_id = :taskId")
    fun getTaskById(taskId: Int): Task
}