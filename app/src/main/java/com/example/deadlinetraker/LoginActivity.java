package com.example.deadlinetraker;

import android.content.Intent;
import android.os.Bundle;
import android.util.Patterns;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;

public class LoginActivity extends AppCompatActivity {

    private FirebaseAuth mAuth;
    private FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        mAuth = FirebaseAuth.getInstance();
        db = FirebaseFirestore.getInstance();

        // These IDs now match activity_login.xml perfectly
        EditText emailField = findViewById(R.id.et_login_email);
        EditText passwordField = findViewById(R.id.et_login_password);
        Button loginBtn = findViewById(R.id.btn_login);
        Button signupRedirectBtn = findViewById(R.id.btn_signup_redirect);

        loginBtn.setOnClickListener(v -> {
            String email = emailField.getText().toString().trim();
            String password = passwordField.getText().toString().trim();

            // Validate format before sending to Firebase
            if (email.isEmpty() || !Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                emailField.setError("Valid email required");
                return;
            }

            if (password.isEmpty()) {
                passwordField.setError("Password required");
                return;
            }

            mAuth.signInWithEmailAndPassword(email, password)
                    .addOnCompleteListener(task -> {
                        if (task.isSuccessful() && mAuth.getCurrentUser() != null) {
                            // Proceed to check the role in Firestore
                            checkUserRole(mAuth.getCurrentUser().getUid());
                        } else {
                            // Show specific error from Firebase
                            String error = (task.getException() != null) ?
                                    task.getException().getMessage() : "Unknown authentication error";
                            Toast.makeText(this, "Login Failed: " + error, Toast.LENGTH_LONG).show();
                        }
                    });
        });

        signupRedirectBtn.setOnClickListener(v -> {
            startActivity(new Intent(this, RegisterActivity.class));
        });
    }

    private void checkUserRole(String uid) {
        db.collection("Users").document(uid).get()
                .addOnSuccessListener(doc -> {
                    if (doc.exists()) {
                        String role = doc.getString("role");
                        Intent intent;

                        // Redirect based on role
                        if ("Admin".equals(role)) {
                            intent = new Intent(this, AdminProfileActivity.class);
                        } else if ("Teacher".equals(role)) {
                            intent = new Intent(this, TeacherHomeActivity.class);
                        } else {
                            intent = new Intent(this, StudentHomeActivity.class);
                        }

                        startActivity(intent);
                        finish();
                    } else {
                        Toast.makeText(this, "User data not found in database", Toast.LENGTH_SHORT).show();
                    }
                })
                .addOnFailureListener(e -> {
                    Toast.makeText(this, "Database Error: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                });
    }
}