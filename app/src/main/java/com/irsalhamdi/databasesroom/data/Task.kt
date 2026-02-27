package com.irsalhamdi.databasesroom.data

import androidx.room.Entity
import androidx.room.ColumnInfo
import androidx.room.PrimaryKey

@Entity(tableName = "tasks")
data class Task(
    @ColumnInfo("task_id") @PrimaryKey(autoGenerate = true) val taskId: Int = 0,
    val title: String?,
    val description: String? = null,
    @ColumnInfo("is_starred") val isStarred: Boolean = false,
    @ColumnInfo("is_completed") val isCompleted: Boolean = false
)