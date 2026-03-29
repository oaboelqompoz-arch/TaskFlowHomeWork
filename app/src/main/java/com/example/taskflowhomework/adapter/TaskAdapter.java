package com.example.taskflowhomework.adapter;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.taskflowhomework.database.Task;
import com.example.taskflowhomework.databinding.ItemTaskBinding;

import java.util.ArrayList;
import java.util.List;

public class TaskAdapter extends RecyclerView.Adapter<TaskAdapter.TaskViewHolder> {

    public interface OnTaskClickListener {
        void onTaskClick(Task task);
        void onTaskLongClick(Task task);
    }

    private List<Task> taskList = new ArrayList<>();
    private final OnTaskClickListener listener;

    public TaskAdapter(OnTaskClickListener listener) {
        this.listener = listener;
    }

    public void setTaskList(List<Task> taskList) {
        this.taskList = taskList;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public TaskViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemTaskBinding binding = ItemTaskBinding.inflate(
                LayoutInflater.from(parent.getContext()),
                parent,
                false
        );
        return new TaskViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull TaskViewHolder holder, int position) {
        Task task = taskList.get(position);

        holder.binding.tvTitle.setText(task.getTitle());
        holder.binding.tvCategory.setText(task.getCategory());
        holder.binding.tvDate.setText(task.getDueDate());
        holder.binding.tvPriority.setText(task.getPriority());

        holder.binding.checkCompleted.setChecked(task.isCompleted());

        if (task.getPriority().equalsIgnoreCase("High")) {
            holder.binding.tvPriority.setBackgroundColor(Color.parseColor("#FFCDD2"));
        } else if (task.getPriority().equalsIgnoreCase("Medium")) {
            holder.binding.tvPriority.setBackgroundColor(Color.parseColor("#FFE0B2"));
        } else {
            holder.binding.tvPriority.setBackgroundColor(Color.parseColor("#C8E6C9"));
        }

        holder.itemView.setOnClickListener(v -> listener.onTaskClick(task));
        holder.itemView.setOnLongClickListener(v -> {
            listener.onTaskLongClick(task);
            return true;
        });
    }

    @Override
    public int getItemCount() {
        return taskList.size();
    }

    static class TaskViewHolder extends RecyclerView.ViewHolder {
        ItemTaskBinding binding;

        public TaskViewHolder(ItemTaskBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }
}