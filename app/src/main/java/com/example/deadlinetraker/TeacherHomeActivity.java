package com.example.deadlinetraker;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class TeacherHomeActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_teacher_home);

        // --- UI Initialization ---
        ImageView btnBack = findViewById(R.id.btn_back);
        TextView btnCreateClass = findViewById(R.id.btn_create_class);
        ImageButton navTasks = findViewById(R.id.nav_tasks);
        ImageButton navHome = findViewById(R.id.nav_home);
        ImageButton navSettings = findViewById(R.id.nav_settings);

        RecyclerView recyclerView = findViewById(R.id.rv_classes);
        TextView emptyText = findViewById(R.id.tv_empty_state);

        // --- Data & RecyclerView Logic ---
        // For testing purposes, initializing an empty list
        List<ClassModel> classList = new ArrayList<>();

        // Logic to toggle between the list and the "Empty Class" message
        if (classList.isEmpty()) {
            emptyText.setVisibility(View.VISIBLE);
            recyclerView.setVisibility(View.GONE);
        } else {
            emptyText.setVisibility(View.GONE);
            recyclerView.setVisibility(View.VISIBLE);

            // Set up the adapter and layout manager
            ClassAdapter adapter = new ClassAdapter(classList);
            recyclerView.setLayoutManager(new LinearLayoutManager(this));
            recyclerView.setAdapter(adapter);
        }

        // --- Click Listeners ---

        // Back Button: Closes the dashboard
        if (btnBack != null) {
            btnBack.setOnClickListener(v -> finish());
        }

        // Create Class Button: Navigates to the creation form
        if (btnCreateClass != null) {
            btnCreateClass.setOnClickListener(v -> {
                Intent intent = new Intent(TeacherHomeActivity.this, CreateClassActivity.class);
                startActivity(intent);
            });
        }

        // Bottom Nav - Home: Refreshes the activity
        if (navHome != null) {
            navHome.setOnClickListener(v -> {
                Intent intent = new Intent(this, TeacherHomeActivity.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_NO_ANIMATION);
                startActivity(intent);
                finish();
            });
        }

        // Bottom Nav - Tasks: Placeholder for Task List logic
        if (navTasks != null) {
            navTasks.setOnClickListener(v -> {
                Toast.makeText(this, "Opening Task List...", Toast.LENGTH_SHORT).show();
                // Future: startActivity(new Intent(this, TaskListActivity.class));
            });
        }

        // Bottom Nav - Settings: Redirects to Admin Profile
        if (navSettings != null) {
            navSettings.setOnClickListener(v -> {
                Intent intent = new Intent(this, AdminProfileActivity.class);
                startActivity(intent);
            });
        }
    }
}