package com.example.deadlinetraker;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        // Linking IDs based on your XML
        EditText idField = findViewById(R.id.et_id);
        Button loginBtn = findViewById(R.id.btn_login);
        Button signupRedirectBtn = findViewById(R.id.btn_signup_redirect);

        loginBtn.setOnClickListener(v -> {
            String userID = idField.getText().toString().trim();

            if (userID.isEmpty()) {
                Toast.makeText(this, "Please enter your ID", Toast.LENGTH_SHORT).show();
                return;
            }

            // Direction Logic: Based on ID input
            if (userID.contains("admin") || userID.contains("teacher")) {
                // If ID contains 'admin' or 'teacher', go to Teacher Dashboard
                startActivity(new Intent(this, TeacherHomeActivity.class));
                Toast.makeText(this, "Welcome Teacher!", Toast.LENGTH_SHORT).show();
            } else {
                // Otherwise go to Student Dashboard
                startActivity(new Intent(this, StudentHomeActivity.class));
                Toast.makeText(this, "Welcome Student!", Toast.LENGTH_SHORT).show();
            }
            finish();
        });

        // Redirect to Register Page
        signupRedirectBtn.setOnClickListener(v -> {
            startActivity(new Intent(this, RegisterActivity.class));
        });
    }
}