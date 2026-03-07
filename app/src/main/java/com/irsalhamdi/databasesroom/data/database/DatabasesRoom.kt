package com.irsalhamdi.databasesroom.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase
import com.irsalhamdi.databasesroom.data.model.Task
import com.irsalhamdi.databasesroom.data.model.TaskList

@Database(entities = [Task::class, TaskList::class], version = 5)
abstract class DatabasesRoom: RoomDatabase(){
    abstract fun getTaskDao(): TaskDao

    abstract fun getTaskListDao(): TaskListDao
    companion object{
        @Volatile
        private var INSTANCE: DatabasesRoom? = null

        private val MIGRATION_3_4 = object : Migration(3, 4) {
            override fun migrate(database: SupportSQLiteDatabase) {
                database.execSQL("CREATE TABLE IF NOT EXISTS `task_lists` (`task_lists_id` INTEGER NOT NULL, `name` TEXT NOT NULL, PRIMARY KEY(`task_lists_id`))")
            }
        }

        fun getDatabase(context: Context): DatabasesRoom{
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context,
                    DatabasesRoom::class.java,
                    "tasks.db"
                )
                    .fallbackToDestructiveMigration(false)
                    .addCallback(object: Callback() {
                        override fun onCreate(db: SupportSQLiteDatabase) {
                            super.onCreate(db)
                            db.execSQL("INSERT INTO task_lists (task_lists_id, name) VALUES (1, 'Home')")
                        }
                    })
                    .allowMainThreadQueries()
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}


