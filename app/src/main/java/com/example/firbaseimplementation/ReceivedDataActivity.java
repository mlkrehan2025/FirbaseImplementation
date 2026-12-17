package com.example.firbaseimplementation;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.firestore.FirebaseFirestore;

import java.util.ArrayList;

public class ReceivedDataActivity extends AppCompatActivity {

    ListView listStudents;
    TextView tvEmpty;
    Button btnBack;

    FirebaseFirestore db;

    ArrayList<String> studentList;
    ArrayAdapter<String> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_received);

        db = FirebaseFirestore.getInstance();

        listStudents = findViewById(R.id.listStudents);
        tvEmpty = findViewById(R.id.tvEmpty);
        btnBack = findViewById(R.id.btnBack);

        studentList = new ArrayList<>();

        adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                studentList
        );

        listStudents.setAdapter(adapter);

        loadStudents();

        btnBack.setOnClickListener(v -> finish());
    }

    private void loadStudents() {

        db.collection("students")
                .get()
                .addOnSuccessListener(querySnapshot -> {

                    studentList.clear();

                    if (querySnapshot.isEmpty()) {

                        tvEmpty.setVisibility(TextView.VISIBLE);
                        listStudents.setVisibility(ListView.GONE);

                    } else {

                        tvEmpty.setVisibility(TextView.GONE);
                        listStudents.setVisibility(ListView.VISIBLE);

                        for (var document : querySnapshot.getDocuments()) {

                            String studentId = document.getId();
                            String name = document.getString("name");
                            String section = document.getString("section");

                            String studentDetails =
                                    "Student ID: " + studentId +
                                            "\nStudent Name: " + name +
                                            "\nSection: " + section;

                            studentList.add(studentDetails);
                        }

                        adapter.notifyDataSetChanged();
                    }

                })
                .addOnFailureListener(e -> {

                    Toast.makeText(this,
                            "Error loading students: " + e.getMessage(),
                            Toast.LENGTH_LONG).show();

                });
    }
}
