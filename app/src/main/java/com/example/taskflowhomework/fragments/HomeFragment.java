package com.example.taskflowhomework.fragments;

import android.app.AlertDialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.appcompat.widget.SearchView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.taskflowhomework.R;
import com.example.taskflowhomework.adapter.TaskAdapter;
import com.example.taskflowhomework.database.AppDatabase;
import com.example.taskflowhomework.database.Task;
import com.example.taskflowhomework.databinding.FragmentHomeBinding;

import java.util.List;

public class HomeFragment extends Fragment {

    private FragmentHomeBinding binding;
    private AppDatabase database;
    private TaskAdapter adapter;

    public HomeFragment() {
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        binding = FragmentHomeBinding.inflate(inflater, container, false);
        database = AppDatabase.getInstance(requireContext());

        setupRecycler();
        loadTasks();
        setupSearch();
        setupButtons();

        return binding.getRoot();
    }

    private void setupRecycler() {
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
                showDeleteDialog(task);
            }
        });

        binding.recyclerTasks.setLayoutManager(new LinearLayoutManager(requireContext()));
        binding.recyclerTasks.setAdapter(adapter);
    }

    private void loadTasks() {
        List<Task> tasks = database.taskDao().getAllTasks();
        adapter.setTaskList(tasks);

        if (tasks.isEmpty()) {
            binding.tvEmpty.setVisibility(View.VISIBLE);
        } else {
            binding.tvEmpty.setVisibility(View.GONE);
        }
    }

    private void setupSearch() {
        binding.searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                adapter.setTaskList(database.taskDao().searchTasks(query));
                return true;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                if (newText.trim().isEmpty()) {
                    loadTasks();
                } else {
                    adapter.setTaskList(database.taskDao().searchTasks(newText));
                }
                return true;
            }
        });
    }

    private void setupButtons() {
        binding.btnAll.setOnClickListener(v -> loadTasks());

        binding.btnPending.setOnClickListener(v ->
                adapter.setTaskList(database.taskDao().getPendingTasks()));

        binding.btnCompleted.setOnClickListener(v ->
                adapter.setTaskList(database.taskDao().getCompletedTasks()));

        binding.btnSortDate.setOnClickListener(v ->
                adapter.setTaskList(database.taskDao().sortByDate()));

        binding.btnSortPriority.setOnClickListener(v ->
                adapter.setTaskList(database.taskDao().sortByPriority()));
    }

    private void showDeleteDialog(Task task) {
        new AlertDialog.Builder(requireContext())
                .setTitle("Delete Task")
                .setMessage("Are you sure you want to delete this task?")
                .setPositiveButton("Yes", (dialog, which) -> {
                    database.taskDao().delete(task);
                    loadTasks();
                })
                .setNegativeButton("No", null)
                .show();
    }

    @Override
    public void onResume() {
        super.onResume();
        loadTasks();
    }
}