package com.irsalhamdi.databasesroom.ui.tasks

import android.graphics.Paint
import android.view.ViewGroup
import android.view.LayoutInflater
import android.annotation.SuppressLint
import com.irsalhamdi.databasesroom.data.model.Task
import androidx.recyclerview.widget.RecyclerView
import com.irsalhamdi.databasesroom.databinding.ItemTaskBinding

class TasksAdapter(private val listener: TaskListener): RecyclerView.Adapter<TasksAdapter.ViewHolder>() {
    private var tasks : List<Task> = listOf()

    override fun getItemCount() = tasks.size

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        return ViewHolder(ItemTaskBinding.inflate(inflater, parent, false))
    }

    override fun onBindViewHolder(
        holder: ViewHolder,
        position: Int
    ) {
        holder.bind(tasks[position])
    }

    @SuppressLint("NotifyDataSetChanged")
    fun setTasks(tasks: List<Task>) {
        this.tasks = tasks

        tasks.sortedBy { it.isCompleted }
        notifyDataSetChanged()
    }
    inner class ViewHolder(private val binding: ItemTaskBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(task: Task) {
            binding.apply {
                root.setOnLongClickListener {
                    listener.onTaskDeleted(task)
                    true
                }
                textViewTitle.text = task.title
                textViewDetail.text = task.description
                materialCheckBox.isChecked = task.isCompleted
                checkBoxStart.isChecked = task.isStarred

                if(task.isCompleted){
                    textViewTitle.paintFlags = Paint.STRIKE_THRU_TEXT_FLAG
                    textViewDetail.paintFlags = Paint.STRIKE_THRU_TEXT_FLAG
                }else{
                    textViewTitle.paintFlags = 0
                    textViewDetail.paintFlags = 0
                }

                materialCheckBox.setOnClickListener {
                    val updatedTask = task.copy(isCompleted = materialCheckBox.isChecked)
                    listener.onTaskUpdated(updatedTask)
                }

                checkBoxStart.setOnClickListener {
                    val updatedTask = task.copy(isStarred = checkBoxStart.isChecked)
                    listener.onTaskUpdated(updatedTask)
                }
            }
        }
    }
}