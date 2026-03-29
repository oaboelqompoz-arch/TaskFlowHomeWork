package com.example.taskflowhomework;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.example.taskflowhomework.databinding.ActivityMainBinding;
import com.example.taskflowhomework.fragments.AboutFragment;
import com.example.taskflowhomework.fragments.AddTaskFragment;
import com.example.taskflowhomework.fragments.CompletedTasksFragment;
import com.example.taskflowhomework.fragments.HomeFragment;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        if (savedInstanceState == null) {
            loadFragment(new HomeFragment(), false);
        }

        binding.bottomNavigation.setOnItemSelectedListener(item -> {
            int id = item.getItemId();

            if (id == R.id.nav_home) {
                loadFragment(new HomeFragment(), false);
                return true;
            } else if (id == R.id.nav_add) {
                loadFragment(new AddTaskFragment(), true);
                return true;
            } else if (id == R.id.nav_completed) {
                loadFragment(new CompletedTasksFragment(), true);
                return true;
            } else if (id == R.id.nav_about) {
                loadFragment(new AboutFragment(), true);
                return true;
            }

            return false;
        });
    }

    public void loadFragment(Fragment fragment, boolean addToBackStack) {
        if (addToBackStack) {
            getSupportFragmentManager()
                    .beginTransaction()
                    .replace(R.id.fragment_container, fragment)
                    .addToBackStack(null)
                    .commit();
        } else {
            getSupportFragmentManager()
                    .beginTransaction()
                    .replace(R.id.fragment_container, fragment)
                    .commit();
        }
    }
}