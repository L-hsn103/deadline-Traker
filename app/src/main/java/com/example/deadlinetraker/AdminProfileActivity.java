package com.example.deadlinetraker;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

// follow data and layout formatting precisely for administrator
public class AdminProfileActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Link to the new layout
        setContentView(R.layout.activity_admin_profile);

        // Initialize UI components using unique IDs
        ImageView btnBack = findViewById(R.id.btn_back_profile);
        EditText etName = findViewById(R.id.et_profile_name);
        EditText etId = findViewById(R.id.et_profile_id);
        EditText etEmail = findViewById(R.id.et_profile_email);
        TextView tvChangePass = findViewById(R.id.tv_change_password);
        Button btnLogout = findViewById(R.id.btn_logout);

        // Closes this activity and returns to Teacher Dashboard
        if (btnBack != null) {
            btnBack.setOnClickListener(v -> finish());
        }

        // --- Data Population (Placeholder Logic) ---
        // For now, these are static. We will connect Firebase to load real Admin data here next.
        if (etName != null) etName.setText("John Doe (Admin)");
        if (etId != null) etId.setText("ADM001");
        if (etEmail != null) etEmail.setText("john.admin@school.edu");

        // --- Core Functions ---

        // Placeholder for Password Change flow
        if (tvChangePass != null) {
            tvChangePass.setOnClickListener(v -> {
                Toast.makeText(this, "Opening Change Password Form...", Toast.LENGTH_SHORT).show();
            });
        }

        // --- Unique Requirement: Logout Logic ---
        if (btnLogout != null) {
            btnLogout.setOnClickListener(v -> {
                // Future: Add code here to clear the session/token in Firebase
                Toast.makeText(this, "Admin Logging Out...", Toast.LENGTH_SHORT).show();

                // Redirect User to the main Login Screen
                Intent intent = new Intent(AdminProfileActivity.this, LoginActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK); // Clear screen stack
                startActivity(intent);
                finish(); // Close Admin Profile
            });
        }
    }
}