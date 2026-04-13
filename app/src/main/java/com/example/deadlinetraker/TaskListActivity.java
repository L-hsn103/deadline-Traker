package com.example.deadlinetraker;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;

public class TaskListActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_task_list);

        ImageView btnBack = findViewById(R.id.btn_back_task);
        if (btnBack != null) btnBack.setOnClickListener(v -> finish());

        // Ensure these IDs exist in your activity_task_list.xml
        LinearLayout item1 = findViewById(R.id.task_item_1);
        LinearLayout item2 = findViewById(R.id.task_item_2);

        if (item1 != null) {
            item1.setOnClickListener(v -> {
                Intent i = new Intent(this, TaskDetailsActivity.class);
                i.putExtra("COURSE_TITLE", "Course Title 1");
                startActivity(i);
            });
        }

        if (item2 != null) {
            item2.setOnClickListener(v -> {
                Intent i = new Intent(this, TaskDetailsActivity.class);
                i.putExtra("COURSE_TITLE", "Course Title 2");
                startActivity(i);
            });
        }
    }
}