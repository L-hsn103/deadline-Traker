package com.example.deadlinetraker;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class CreateClassActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_create_class);

        // Initialize UI components
        ImageView btnBack = findViewById(R.id.btn_back_form);
        EditText etDept = findViewById(R.id.et_form_department);
        EditText etBatch = findViewById(R.id.et_form_batch);
        EditText etCourse = findViewById(R.id.et_form_course_name);
        EditText etCode = findViewById(R.id.et_form_course_code);
        Button btnCreate = findViewById(R.id.btn_final_create_class);

        // Back button to close the form
        if (btnBack != null) {
            btnBack.setOnClickListener(v -> finish());
        }

        // Logic for Create Button click
        if (btnCreate != null) {
            btnCreate.setOnClickListener(v -> {
                String dept = etDept.getText().toString().trim();
                String batch = etBatch.getText().toString().trim();

                if (dept.isEmpty() || batch.isEmpty()) {
                    Toast.makeText(this, "Please enter Dept and Batch", Toast.LENGTH_SHORT).show();
                    return;
                }

                // English Note: Here we will add Firebase logic to auto-add students
                // matching the Dept and Batch from the database.
                Toast.makeText(this, "Class created for " + dept + " " + batch, Toast.LENGTH_LONG).show();
                finish();
            });
        }
    }
}