package com.example.deadlinetraker;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;

import java.util.ArrayList;
import java.util.List;

public class TeacherHomeActivity extends AppCompatActivity {

    private FirebaseFirestore db;
    private FirebaseAuth mAuth;
    private ClassAdapter adapter;
    private List<ClassModel> classList;
    private RecyclerView recyclerView;
    private TextView emptyText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_teacher_home);

        db = FirebaseFirestore.getInstance();
        mAuth = FirebaseAuth.getInstance();

        // UI Linkage
        ImageView btnBack = findViewById(R.id.btn_back);
        TextView btnCreateClass = findViewById(R.id.btn_create_class);
        ImageButton navTasks = findViewById(R.id.nav_tasks);
        ImageButton navHome = findViewById(R.id.nav_home);
        ImageButton navSettings = findViewById(R.id.nav_settings);

        recyclerView = findViewById(R.id.rv_classes);
        emptyText = findViewById(R.id.tv_empty_state);

        // Setup RecyclerView
        classList = new ArrayList<>();
        adapter = new ClassAdapter(classList);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        fetchTeacherClasses();

        // --- Listeners ---

        if (btnBack != null) btnBack.setOnClickListener(v -> finish());

        if (btnCreateClass != null) {
            btnCreateClass.setOnClickListener(v ->
                    startActivity(new Intent(TeacherHomeActivity.this, CreateClassActivity.class)));
        }

        // Fixed: Added listeners for your bottom navigation
        if (navTasks != null) {
            navTasks.setOnClickListener(v ->
                    startActivity(new Intent(TeacherHomeActivity.this, TaskListActivity.class)));
        }

        if (navSettings != null) {
            navSettings.setOnClickListener(v ->
                    startActivity(new Intent(TeacherHomeActivity.this, ProfileActivity.class)));
        }

        // navHome just refreshes or does nothing since we are already home
        if (navHome != null) {
            navHome.setOnClickListener(v -> fetchTeacherClasses());
        }
    }

    private void fetchTeacherClasses() {
        if (mAuth.getCurrentUser() == null) return;

        String currentTeacherId = mAuth.getCurrentUser().getUid();

        // Use a SnapshotListener so the UI updates automatically if a class is added
        db.collection("Classes")
                .whereEqualTo("teacherUid", currentTeacherId)
                .addSnapshotListener((value, error) -> {
                    if (error != null) {
                        Toast.makeText(this, "Error loading classes", Toast.LENGTH_SHORT).show();
                        return;
                    }
                    if (value != null) {
                        classList.clear();
                        for (QueryDocumentSnapshot doc : value) {
                            ClassModel model = doc.toObject(ClassModel.class);
                            classList.add(model);
                        }

                        if (classList.isEmpty()) {
                            emptyText.setVisibility(View.VISIBLE);
                            recyclerView.setVisibility(View.GONE);
                        } else {
                            emptyText.setVisibility(View.GONE);
                            recyclerView.setVisibility(View.VISIBLE);
                            adapter.notifyDataSetChanged();
                        }
                    }
                });
    }
}