package com.example.todocollaborativeapp.ui.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.CheckBox
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.todocollaborativeapp.R
import com.example.todocollaborativeapp.model.Task

class TaskAdapter(
    private var tasks: List<Task> = emptyList(),
    private val onTaskChecked: (Task, Boolean) -> Unit = { _, _ -> },
    private val onTaskClicked: (Task) -> Unit = { _ -> }
) : RecyclerView.Adapter<TaskAdapter.TaskViewHolder>() {

    class TaskViewHolder(parent: ViewGroup) : RecyclerView.ViewHolder(
        LayoutInflater.from(parent.context).inflate(R.layout.item_task, parent, false)
    ) {
        val titleTextView: TextView = itemView.findViewById(R.id.tv_task_title)
        val assignedToTextView: TextView = itemView.findViewById(R.id.tv_assigned_to)
        val completedCheckBox: CheckBox = itemView.findViewById(R.id.cb_completed)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TaskViewHolder {
        return TaskViewHolder(parent)
    }

    override fun onBindViewHolder(holder: TaskViewHolder, position: Int) {
        val task = tasks[position]

        holder.titleTextView.text = task.title
        holder.assignedToTextView.text = "Assigné à: ${task.assignedTo}"
        holder.completedCheckBox.isChecked = task.completed

        // Gestion du changement de statut
        holder.completedCheckBox.setOnCheckedChangeListener { _, isChecked ->
            onTaskChecked(task, isChecked)
        }

        // Gestion du clic sur l'item
        holder.itemView.setOnClickListener {
            onTaskClicked(task)
        }

        // Changement de style selon le statut
        if (task.completed) {
            holder.titleTextView.setAlpha(0.6f)
            holder.assignedToTextView.setAlpha(0.6f)
        } else {
            holder.titleTextView.setAlpha(1f)
            holder.assignedToTextView.setAlpha(1f)
        }
    }

    override fun getItemCount(): Int = tasks.size

    fun updateTasks(newTasks: List<Task>) {
        tasks = newTasks
        notifyDataSetChanged()
    }
}