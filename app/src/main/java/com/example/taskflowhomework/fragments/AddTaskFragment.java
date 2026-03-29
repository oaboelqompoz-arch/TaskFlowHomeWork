package com.example.taskflowhomework.fragments;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Toast;

import androidx.fragment.app.Fragment;

import com.example.taskflowhomework.R;
import com.example.taskflowhomework.database.AppDatabase;
import com.example.taskflowhomework.database.Task;
import com.example.taskflowhomework.databinding.FragmentAddTaskBinding;

import java.util.Calendar;

public class AddTaskFragment extends Fragment {

    private FragmentAddTaskBinding binding;
    private AppDatabase database;
    private int editTaskId = -1;

    public AddTaskFragment() {
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        binding = FragmentAddTaskBinding.inflate(inflater, container, false);
        database = AppDatabase.getInstance(requireContext());

        setupSpinners();
        setupDatePicker();
        checkEditMode();

        binding.btnSaveTask.setOnClickListener(v -> saveTask());

        return binding.getRoot();
    }

    private void setupSpinners() {
        String[] categories = {"Study", "Work", "Shopping", "Personal"};
        String[] priorities = {"High", "Medium", "Low"};

        ArrayAdapter<String> categoryAdapter = new ArrayAdapter<>(
                requireContext(), android.R.layout.simple_spinner_dropdown_item, categories);
        binding.spinnerCategory.setAdapter(categoryAdapter);

        ArrayAdapter<String> priorityAdapter = new ArrayAdapter<>(
                requireContext(), android.R.layout.simple_spinner_dropdown_item, priorities);
        binding.spinnerPriority.setAdapter(priorityAdapter);
    }

    private void setupDatePicker() {
        binding.etDate.setOnClickListener(v -> {
            Calendar calendar = Calendar.getInstance();
            int year = calendar.get(Calendar.YEAR);
            int month = calendar.get(Calendar.MONTH);
            int day = calendar.get(Calendar.DAY_OF_MONTH);

            DatePickerDialog dialog = new DatePickerDialog(requireContext(),
                    (view, selectedYear, selectedMonth, selectedDay) -> {
                        String date = selectedDay + "/" + (selectedMonth + 1) + "/" + selectedYear;
                        binding.etDate.setText(date);
                    }, year, month, day);

            dialog.show();
        });
    }

    private void checkEditMode() {
        if (getArguments() != null) {
            editTaskId = getArguments().getInt("task_id", -1);

            if (editTaskId != -1) {
                Task task = database.taskDao().getTaskById(editTaskId);

                if (task != null) {
                    binding.tvTitle.setText("Edit Task");
                    binding.etTitle.setText(task.getTitle());
                    binding.etDescription.setText(task.getDescription());
                    binding.etDate.setText(task.getDueDate());

                    setSpinnerSelection(binding.spinnerCategory, task.getCategory());
                    setSpinnerSelection(binding.spinnerPriority, task.getPriority());
                    binding.switchCompleted.setChecked(task.isCompleted());
                }
            }
        }
    }

    private void setSpinnerSelection(android.widget.Spinner spinner, String value) {
        for (int i = 0; i < spinner.getCount(); i++) {
            if (spinner.getItemAtPosition(i).toString().equals(value)) {
                spinner.setSelection(i);
                break;
            }
        }
    }

    private void saveTask() {
        String title = binding.etTitle.getText().toString().trim();
        String description = binding.etDescription.getText().toString().trim();
        String date = binding.etDate.getText().toString().trim();
        String category = binding.spinnerCategory.getSelectedItem().toString();
        String priority = binding.spinnerPriority.getSelectedItem().toString();
        boolean completed = binding.switchCompleted.isChecked();

        if (TextUtils.isEmpty(title) || TextUtils.isEmpty(description) || TextUtils.isEmpty(date)) {
            Toast.makeText(requireContext(), "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        if (editTaskId == -1) {
            Task task = new Task(title, description, category, date, priority, completed);
            database.taskDao().insert(task);
            Toast.makeText(requireContext(), "Task added successfully", Toast.LENGTH_SHORT).show();
        } else {
            Task task = database.taskDao().getTaskById(editTaskId);
            if (task != null) {
                task.setTitle(title);
                task.setDescription(description);
                task.setCategory(category);
                task.setDueDate(date);
                task.setPriority(priority);
                task.setCompleted(completed);
                database.taskDao().update(task);
                Toast.makeText(requireContext(), "Task updated successfully", Toast.LENGTH_SHORT).show();
            }
        }

        requireActivity().getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragment_container, new HomeFragment())
                .commit();
    }
}