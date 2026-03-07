package com.irsalhamdi.databasesroom.data.model

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey

@Entity(
    tableName = "tasks",
    foreignKeys = [
        ForeignKey(
            entity = TaskList::class,
            parentColumns = ["task_lists_id"],
            childColumns = ["list_id"],
            onDelete = ForeignKey.CASCADE
        )
    ]
)
data class Task(
    @ColumnInfo("task_id") @PrimaryKey(autoGenerate = true) val taskId: Int = 0,
    val title: String?,
    val description: String? = null,
    @ColumnInfo("is_starred") val isStarred: Boolean = false,
    @ColumnInfo("is_completed") val isCompleted: Boolean = false,
    @ColumnInfo("list_id") val list_id: Int
)