package com.irsalhamdi.databasesroom.ui

import android.os.Bundle
import android.view.View
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.isVisible
import androidx.core.widget.addTextChangedListener
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.lifecycle.lifecycleScope
import androidx.viewpager2.adapter.FragmentStateAdapter
import com.google.android.material.bottomsheet.BottomSheetDialog
import com.google.android.material.tabs.TabLayoutMediator
import com.irsalhamdi.databasesroom.R
import com.irsalhamdi.databasesroom.data.model.TaskList
import com.irsalhamdi.databasesroom.databinding.ActivityMainBinding
import com.irsalhamdi.databasesroom.databinding.DialogAddTaskListBinding
import com.irsalhamdi.databasesroom.databinding.DialogAddTasksBinding
import com.irsalhamdi.databasesroom.databinding.TabButtonBinding
import com.irsalhamdi.databasesroom.ui.tasks.StarredTaskFragment
import com.irsalhamdi.databasesroom.ui.tasks.TasksFragment
import com.irsalhamdi.databasesroom.util.InputValidator
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {
    private val viewModel: MainViewModel by viewModels()
    private lateinit var binding: ActivityMainBinding
    private var currentTaskList: List<TaskList> = emptyList()
    private var mediator: TabLayoutMediator? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupObservers()
        
        binding.floatingActionButton.setOnClickListener { 
            showAddTaskDialog() 
        }
    }

    private fun setupObservers() {
        lifecycleScope.launch {
            viewModel.getTaskList().collect { taskLists ->
                currentTaskList = taskLists
                
                binding.pager.adapter = PagerAdapter(this@MainActivity, taskLists)
                
                mediator?.detach()
                mediator = TabLayoutMediator(binding.tabLayout, binding.pager) { tab, position ->
                    when (position) {
                        0 -> {
                            tab.icon = ContextCompat.getDrawable(this@MainActivity, R.drawable.icon_start)
                        }
                        taskLists.size + 1 -> {
                            val buttonBinding = TabButtonBinding.inflate(layoutInflater)
                            buttonBinding.root.setOnClickListener { showAddTaskListDialog() }
                            tab.customView = buttonBinding.root
                        }
                        else -> {
                            tab.text = taskLists[position - 1].name
                        }
                    }
                }
                mediator?.attach()

                if (binding.pager.currentItem == 0 && taskLists.isNotEmpty()) {
                    binding.pager.setCurrentItem(1, false)
                }
            }
        }
    }

    private fun showAddTaskListDialog() {
        DialogAddTaskListBinding.inflate(layoutInflater).apply {
            val dialog = BottomSheetDialog(this@MainActivity)
            dialog.setContentView(root)
            
            buttonSaveList.setOnClickListener {
                val listName = editTextListName.text.toString()
                if (InputValidator.isValidInput(listName)) {
                    viewModel.addNewTaskList(listName)
                    dialog.dismiss()
                }
            }
            dialog.show()
        }
    }

    private fun showAddTaskDialog() {
        DialogAddTasksBinding.inflate(layoutInflater).apply {
            val dialog = BottomSheetDialog(this@MainActivity)
            dialog.setContentView(root)

            buttonSaveTask.isEnabled = false
            editTextTaskTitle.addTextChangedListener { input ->
                buttonSaveTask.isEnabled = InputValidator.isValidInput(input?.toString())
            }

            imageButtonShowDetails.setOnClickListener {
                editTextTaskDescription.visibility = if (editTextTaskDescription.isVisible) View.GONE else View.VISIBLE
            }

            buttonSaveTask.setOnClickListener {
                val currentPos = binding.pager.currentItem
                if (currentPos > 0 && currentPos <= currentTaskList.size) {
                    val selectedTaskListId = currentTaskList[currentPos - 1].id
                    viewModel.createTask(
                        editTextTaskTitle.text.toString(),
                        editTextTaskDescription.text.toString(),
                        selectedTaskListId
                    )
                }
                dialog.dismiss()
            }
            dialog.show()
        }
    }

    class PagerAdapter(activity: FragmentActivity, private val taskLists: List<TaskList>) : FragmentStateAdapter(activity) {
        override fun getItemCount(): Int = taskLists.size + 2

        override fun createFragment(position: Int): Fragment {
            return when (position) {
                0 -> StarredTaskFragment()
                taskLists.size + 1 -> Fragment()
                else -> TasksFragment.newInstance(taskLists[position - 1].id)
            }
        }
    }
}
