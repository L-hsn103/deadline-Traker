package com.example.deadlinetraker;

import android.content.Intent;
import android.os.Bundle;
import android.util.Patterns;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;
import java.util.HashMap;
import java.util.Map;

public class RegisterActivity extends AppCompatActivity {

    private boolean isStudent = true;
    private FirebaseAuth mAuth;
    private FirebaseFirestore db;
    private EditText etEmail, etPassword, etName, etId, etDept, etBatch;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        mAuth = FirebaseAuth.getInstance();
        db = FirebaseFirestore.getInstance();

        etEmail = findViewById(R.id.et_register_email);
        etPassword = findViewById(R.id.et_register_password);
        etName = findViewById(R.id.et_register_name);
        etId = findViewById(R.id.et_register_id);
        etDept = findViewById(R.id.et_register_dept);
        etBatch = findViewById(R.id.et_register_batch);

        ImageView btnBack = findViewById(R.id.btn_back_register);
        Button btnStudentToggle = findViewById(R.id.btn_toggle_student);
        Button btnAdminToggle = findViewById(R.id.btn_toggle_admin);
        LinearLayout studentFields = findViewById(R.id.layout_student_fields);
        Button btnRegister = findViewById(R.id.btn_register_final);

        btnBack.setOnClickListener(v -> finish());

        btnStudentToggle.setOnClickListener(v -> {
            isStudent = true;
            studentFields.setVisibility(View.VISIBLE);
        });

        btnAdminToggle.setOnClickListener(v -> {
            isStudent = false;
            studentFields.setVisibility(View.GONE);
        });

        btnRegister.setOnClickListener(v -> performRegistration());
    }

    private void performRegistration() {
        String email = etEmail.getText().toString().trim();
        String password = etPassword.getText().toString().trim();
        String name = etName.getText().toString().trim();

        // VALIDATION: Prevents "Badly Formatted" error
        if (email.isEmpty() || !Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            etEmail.setError("Enter a valid email");
            return;
        }
        if (password.length() < 6) {
            etPassword.setError("Password must be at least 6 characters");
            return;
        }

        mAuth.createUserWithEmailAndPassword(email, password)
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        saveUserToFirestore(mAuth.getCurrentUser().getUid(), name, email);
                    } else {
                        Toast.makeText(this, "Error: " + task.getException().getMessage(), Toast.LENGTH_LONG).show();
                    }
                });
    }

    private void saveUserToFirestore(String uid, String name, String email) {
        Map<String, Object> user = new HashMap<>();
        user.put("uid", uid);
        user.put("name", name);
        user.put("email", email);
        user.put("role", isStudent ? "Student" : "Admin");

        if (isStudent) {
            user.put("studentId", etId.getText().toString().trim());
            user.put("department", etDept.getText().toString().trim());
            user.put("batch", etBatch.getText().toString().trim());
        }

        db.collection("Users").document(uid).set(user)
                .addOnSuccessListener(aVoid -> {
                    startActivity(new Intent(RegisterActivity.this, LoginActivity.class));
                    finish();
                });
    }
}