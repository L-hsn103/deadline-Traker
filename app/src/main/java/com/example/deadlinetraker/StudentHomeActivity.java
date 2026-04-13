package com.example.deadlinetraker;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class StudentHomeActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_student_home);

        // 1. Linking the Task Navigation
        TextView tvUpcomingTitle = findViewById(R.id.tv_upcoming_title);
        LinearLayout taskItemHome = findViewById(R.id.task_item_home);

        // 2. Linking the Bottom Menu Buttons
        ImageButton btnTasks = findViewById(R.id.nav_tasks);
        ImageButton btnSettings = findViewById(R.id.nav_settings);

        // --- TASK LOGIC ---

        // Click the TEXT title to see the FULL LIST
        if (tvUpcomingTitle != null) {
            tvUpcomingTitle.setOnClickListener(v -> {
                startActivity(new Intent(this, TaskListActivity.class));
            });
        }

        // Click the BOX to see the TASK DETAILS
        if (taskItemHome != null) {
            taskItemHome.setOnClickListener(v -> {
                Intent intent = new Intent(this, TaskDetailsActivity.class);
                intent.putExtra("COURSE_TITLE", "Algorithms Assignment");
                startActivity(intent);
            });
        }

        // --- SETTINGS & PROFILE LOGIC (Bringing it back!) ---

        // This re-connects your Student Information/Profile page
        if (btnSettings != null) {
            btnSettings.setOnClickListener(v -> {
                startActivity(new Intent(this, ProfileActivity.class));
            });
        }

        // Bottom nav shortcut to List
        if (btnTasks != null) {
            btnTasks.setOnClickListener(v -> {
                startActivity(new Intent(this, TaskListActivity.class));
            });
        }
    }
}