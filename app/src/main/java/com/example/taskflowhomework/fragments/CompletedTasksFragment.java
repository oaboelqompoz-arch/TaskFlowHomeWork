package com.example.taskflowhomework.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.taskflowhomework.R;
import com.example.taskflowhomework.adapter.TaskAdapter;
import com.example.taskflowhomework.database.AppDatabase;
import com.example.taskflowhomework.database.Task;
import com.example.taskflowhomework.databinding.FragmentCompletedTasksBinding;

import java.util.List;

public class CompletedTasksFragment extends Fragment {

    private FragmentCompletedTasksBinding binding;
    private AppDatabase database;
    private TaskAdapter adapter;

    public CompletedTasksFragment() {
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        binding = FragmentCompletedTasksBinding.inflate(inflater, container, false);
        database = AppDatabase.getInstance(requireContext());

        adapter = new TaskAdapter(new TaskAdapter.OnTaskClickListener() {
            @Override
            public void onTaskClick(Task task) {
                TaskDetailsFragment fragment = new TaskDetailsFragment();
                Bundle bundle = new Bundle();
                bundle.putInt("task_id", task.getId());
                fragment.setArguments(bundle);

                requireActivity().getSupportFragmentManager()
                        .beginTransaction()
                        .replace(R.id.fragment_container, fragment)
                        .addToBackStack(null)
                        .commit();
            }

            @Override
            public void onTaskLongClick(Task task) {
            }
        });

        binding.recyclerCompleted.setLayoutManager(new LinearLayoutManager(requireContext()));
        binding.recyclerCompleted.setAdapter(adapter);

        loadCompletedTasks();

        return binding.getRoot();
    }

    private void loadCompletedTasks() {
        List<Task> tasks = database.taskDao().getCompletedTasks();
        adapter.setTaskList(tasks);

        if (tasks.isEmpty()) {
            binding.tvEmptyCompleted.setVisibility(View.VISIBLE);
        } else {
            binding.tvEmptyCompleted.setVisibility(View.GONE);
        }
    }

    @Override
    public void onResume() {
        super.onResume();
        loadCompletedTasks();
    }
}