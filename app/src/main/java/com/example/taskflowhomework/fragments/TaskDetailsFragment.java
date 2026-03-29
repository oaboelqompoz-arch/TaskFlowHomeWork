package com.example.taskflowhomework.fragments;

import android.app.AlertDialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.fragment.app.Fragment;

import com.example.taskflowhomework.R;
import com.example.taskflowhomework.database.AppDatabase;
import com.example.taskflowhomework.database.Task;
import com.example.taskflowhomework.databinding.FragmentTaskDetailsBinding;

public class TaskDetailsFragment extends Fragment {

    private FragmentTaskDetailsBinding binding;
    private AppDatabase database;
    private Task task;

    public TaskDetailsFragment() {
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        binding = FragmentTaskDetailsBinding.inflate(inflater, container, false);
        database = AppDatabase.getInstance(requireContext());

        if (getArguments() != null) {
            int taskId = getArguments().getInt("task_id", -1);
            task = database.taskDao().getTaskById(taskId);

            if (task != null) {
                showTaskData(task);
            }
        }

        binding.btnDelete.setOnClickListener(v -> showDeleteDialog());
        binding.btnEdit.setOnClickListener(v -> openEditScreen());
        binding.btnToggleStatus.setOnClickListener(v -> toggleStatus());

        return binding.getRoot();
    }

    private void showTaskData(Task task) {
        binding.tvTaskTitle.setText(task.getTitle());
        binding.tvTaskDescription.setText(task.getDescription());
        binding.tvTaskCategory.setText("Category: " + task.getCategory());
        binding.tvTaskDate.setText("Date: " + task.getDueDate());
        binding.tvTaskPriority.setText("Priority: " + task.getPriority());
        binding.tvTaskStatus.setText(task.isCompleted() ? "Status: Completed" : "Status: Pending");
    }

    private void toggleStatus() {
        task.setCompleted(!task.isCompleted());
        database.taskDao().update(task);
        showTaskData(task);
        Toast.makeText(requireContext(), "Status updated", Toast.LENGTH_SHORT).show();
    }

    private void openEditScreen() {
        AddTaskFragment fragment = new AddTaskFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("task_id", task.getId());
        fragment.setArguments(bundle);

        requireActivity().getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragment_container, fragment)
                .addToBackStack(null)
                .commit();
    }

    private void showDeleteDialog() {
        new AlertDialog.Builder(requireContext())
                .setTitle("Delete")
                .setMessage("Do you want to delete this task?")
                .setPositiveButton("Yes", (dialog, which) -> {
                    database.taskDao().delete(task);
                    Toast.makeText(requireContext(), "Task deleted", Toast.LENGTH_SHORT).show();

                    requireActivity().getSupportFragmentManager()
                            .beginTransaction()
                            .replace(R.id.fragment_container, new HomeFragment())
                            .commit();
                })
                .setNegativeButton("No", null)
                .show();
    }
}