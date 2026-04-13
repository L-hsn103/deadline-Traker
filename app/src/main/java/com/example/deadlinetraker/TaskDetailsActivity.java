package com.example.deadlinetraker;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class TaskDetailsActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_task_details);

        ImageView btnBack = findViewById(R.id.btn_back_details);
        TextView tvTitle = findViewById(R.id.details_course_title);

        if (btnBack != null) btnBack.setOnClickListener(v -> finish());

        if (getIntent() != null) {
            String title = getIntent().getStringExtra("COURSE_TITLE");
            if (tvTitle != null && title != null) tvTitle.setText(title);
        }
    }
}