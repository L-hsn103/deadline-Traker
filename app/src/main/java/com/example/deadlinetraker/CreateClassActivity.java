package com.example.deadlinetraker;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;
import java.util.UUID;

public class CreateClassActivity extends AppCompatActivity {

    private FirebaseFirestore db;
    private FirebaseAuth mAuth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_create_class);

        db = FirebaseFirestore.getInstance();
        mAuth = FirebaseAuth.getInstance();

        ImageView btnBack = findViewById(R.id.btn_back_form);
        EditText etDept = findViewById(R.id.et_form_department);
        EditText etBatch = findViewById(R.id.et_form_batch);
        EditText etCourse = findViewById(R.id.et_form_course_name);
        EditText etCode = findViewById(R.id.et_form_course_code);
        Button btnCreate = findViewById(R.id.btn_final_create_class);

        if (btnBack != null) {
            btnBack.setOnClickListener(v -> finish());
        }

        if (btnCreate != null) {
            btnCreate.setOnClickListener(v -> {
                String dept = etDept.getText().toString().trim();
                String batch = etBatch.getText().toString().trim();
                String courseName = etCourse.getText().toString().trim();
                String courseCode = etCode.getText().toString().trim();

                if (dept.isEmpty() || batch.isEmpty() || courseName.isEmpty() || courseCode.isEmpty()) {
                    Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                    return;
                }

                saveClassToFirestore(dept, batch, courseName, courseCode);
            });
        }
    }

    private void saveClassToFirestore(String dept, String batch, String course, String code) {
        // 1. Check if user is logged in to avoid NullPointerException
        if (mAuth.getCurrentUser() == null) {
            Toast.makeText(this, "User not authenticated", Toast.LENGTH_SHORT).show();
            return;
        }

        String classId = UUID.randomUUID().toString();
        String teacherUid = mAuth.getCurrentUser().getUid();

        // 2. Use your ClassModel instead of a HashMap
        ClassModel classData = new ClassModel(dept, batch, course, code, classId, teacherUid);

        // 3. Save to "Classes" collection
        db.collection("Classes").document(classId)
                .set(classData)
                .addOnSuccessListener(aVoid -> {
                    Toast.makeText(this, "Class created: " + dept + " " + batch, Toast.LENGTH_LONG).show();
                    finish();
                })
                .addOnFailureListener(e -> {
                    Toast.makeText(this, "Error: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                });
    }
}