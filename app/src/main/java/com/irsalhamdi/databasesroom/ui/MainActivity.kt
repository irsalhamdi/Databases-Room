package com.irsalhamdi.databasesroom.ui

import android.os.Bundle
import android.view.View
import kotlin.concurrent.thread
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import com.irsalhamdi.databasesroom.data.Task
import androidx.fragment.app.FragmentActivity
import androidx.appcompat.app.AppCompatActivity
import com.irsalhamdi.databasesroom.data.TaskDao
import com.irsalhamdi.databasesroom.data.DatabasesRoom
import androidx.viewpager2.adapter.FragmentStateAdapter
import com.google.android.material.tabs.TabLayoutMediator
import com.irsalhamdi.databasesroom.ui.tasks.TasksFragment
import com.google.android.material.bottomsheet.BottomSheetDialog
import com.irsalhamdi.databasesroom.databinding.ActivityMainBinding
import com.irsalhamdi.databasesroom.databinding.DialogAddTasksBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val database: DatabasesRoom by lazy {
        DatabasesRoom.getDatabase(this)
    }
    private val taskDao: TaskDao by lazy { database.getTaskDao() }
    private val tasksFragment: TasksFragment = TasksFragment()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater).apply {
            pager.adapter = PagerAdapter(this@MainActivity)

            TabLayoutMediator(tabLayout, pager) { tab, _ ->
                tab.text = "Tasks"
            }.attach()

            floatingActionButton.setOnClickListener { showAddTaskDialog() }
            setContentView(root)
        }
    }

    private fun showAddTaskDialog() {
        DialogAddTasksBinding.inflate(layoutInflater).apply {
            val dialog = BottomSheetDialog(this@MainActivity)

            dialog.setContentView(root)

            imageButtonShowDetails.setOnClickListener {
                editTextTaskDescription.visibility = if (editTextTaskDescription.isVisible) View.GONE else View.VISIBLE
            }

            buttonSaveTask.setOnClickListener {
                val task = Task(
                    title = editTextTaskTitle.text.toString(),
                    description = editTextTaskDescription.text.toString()
                )

                thread {
                    taskDao.insert(task)
                }

                dialog.dismiss()
                tasksFragment.fetchAllTasks()
            }

            dialog.show()
        }
    }

    inner class PagerAdapter(activity: FragmentActivity) : FragmentStateAdapter(activity){
        override fun getItemCount(): Int {
            return 1
        }

        override fun createFragment(position: Int): Fragment {
            return tasksFragment
        }
    }
}