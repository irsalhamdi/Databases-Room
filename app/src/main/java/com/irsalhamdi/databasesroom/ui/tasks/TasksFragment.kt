package com.irsalhamdi.databasesroom.ui.tasks

import android.os.Bundle
import android.view.View
import android.view.ViewGroup
import kotlin.concurrent.thread
import android.view.LayoutInflater
import androidx.fragment.app.Fragment
import com.irsalhamdi.databasesroom.data.Task
import com.irsalhamdi.databasesroom.data.TaskDao
import com.irsalhamdi.databasesroom.data.DatabasesRoom
import com.irsalhamdi.databasesroom.databinding.FragmentTasksBinding

class TasksFragment: Fragment(), TaskListener {
    private lateinit var binding: FragmentTasksBinding
    private val taskDao: TaskDao by lazy {
        DatabasesRoom.getDatabase(requireContext()).getTaskDao()
    }
    private val adapter = TasksAdapter(this)

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentTasksBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.recyclerView.adapter = adapter
        fetchAllTasks()
    }

    fun fetchAllTasks() {
        thread {
            val tasks = taskDao.getAll()
            requireActivity().runOnUiThread {
                adapter.setTasks(tasks)
            }
        }
    }

    override fun onTaskUpdated(task: Task) {
        thread {
            taskDao.update(task)
            fetchAllTasks()
        }
    }
}