package com.example.deadlinetraker;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class RegisterActivity extends AppCompatActivity {

    private boolean isStudent = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        // Linking IDs from your XML
        Button btnStudentToggle = findViewById(R.id.toggle_student);
        Button btnAdminToggle = findViewById(R.id.toggle_admin);
        LinearLayout studentFields = findViewById(R.id.student_only_fields);
        Button btnRegister = findViewById(R.id.btn_main_register);

        // Toggle logic: Student vs Admin
        btnStudentToggle.setOnClickListener(v -> {
            isStudent = true;
            studentFields.setVisibility(View.VISIBLE);
            btnStudentToggle.setBackgroundTintList(getColorStateList(R.color.blue_light));
            btnAdminToggle.setBackgroundTintList(getColorStateList(R.color.white));
        });

        btnAdminToggle.setOnClickListener(v -> {
            isStudent = false;
            studentFields.setVisibility(View.GONE);
            btnAdminToggle.setBackgroundTintList(getColorStateList(R.color.blue_light));
            btnStudentToggle.setBackgroundTintList(getColorStateList(R.color.white));
        });

        // Registration button logic
        btnRegister.setOnClickListener(v -> {
            Toast.makeText(this, "Registration Successful! Please Login.", Toast.LENGTH_SHORT).show();

            // Redirect to Login Page (Not Home)
            Intent intent = new Intent(RegisterActivity.this, LoginActivity.class);
            startActivity(intent);
            finish();
        });
    }
}