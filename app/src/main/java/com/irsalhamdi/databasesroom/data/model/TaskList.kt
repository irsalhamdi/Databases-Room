package com.irsalhamdi.databasesroom.data.model

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import java.io.Serializable

@Entity(tableName = "task_lists")
data class TaskList(
    @ColumnInfo(name = "task_lists_id") @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String
): Serializable