package com.example.taskflowhomework.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.fragment.app.Fragment;

import com.example.taskflowhomework.databinding.FragmentAboutBinding;

public class AboutFragment extends Fragment {

    private FragmentAboutBinding binding;

    public AboutFragment() {
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        binding = FragmentAboutBinding.inflate(inflater, container, false);

        binding.tvAbout.setText(
                "TaskFlow is a simple task management app built using Java, Room Database, RecyclerView, and Fragments.\n\n" +
                        "Features:\n" +
                        "- Add Task\n" +
                        "- Edit Task\n" +
                        "- Delete Task\n" +
                        "- Search Task\n" +
                        "- Completed Tasks\n" +
                        "- Sort and Filter"
        );

        return binding.getRoot();
    }
}