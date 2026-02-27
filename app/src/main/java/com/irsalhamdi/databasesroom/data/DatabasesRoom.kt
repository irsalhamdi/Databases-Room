package com.irsalhamdi.databasesroom.data

import androidx.room.Room
import androidx.room.Database
import android.content.Context
import androidx.room.RoomDatabase

@Database(entities = [Task::class], version = 2)
abstract class DatabasesRoom: RoomDatabase(){
    abstract fun getTaskDao(): TaskDao
    companion object{
        @Volatile
        private var INSTANCE: DatabasesRoom? = null
        fun getDatabase(context: Context): DatabasesRoom{
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context,
                    DatabasesRoom::class.java,
                    "tasks.db"
                )
                    .allowMainThreadQueries()
                    .fallbackToDestructiveMigration(false)
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}


