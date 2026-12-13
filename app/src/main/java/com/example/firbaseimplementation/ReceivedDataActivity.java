package com.example.firbaseimplementation;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.DocumentSnapshot;

public class ReceivedDataActivity extends AppCompatActivity {

    TextView tvRollNo, tvName, tvDepartment;
    Button btnBack;

    FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_received);

        db = FirebaseFirestore.getInstance();

        tvRollNo = findViewById(R.id.tvRollNo);
        tvName = findViewById(R.id.tvName);
        tvDepartment = findViewById(R.id.tvDepartment);

        btnBack = findViewById(R.id.btnBack);

        String rollNo = getIntent().getStringExtra("rollNo");

        db.collection("Students")
                .document(rollNo)
                .get()
                .addOnSuccessListener(documentSnapshot -> {

                    if (documentSnapshot.exists()) {

                        String name = documentSnapshot.getString("name");
                        String department = documentSnapshot.getString("department");

                        tvRollNo.setText("Roll Number: " + rollNo);
                        tvName.setText("Student Name: " + name);
                        tvDepartment.setText("Department: " + department);

                    } else {

                        Toast.makeText(this,
                                "Student data not found",
                                Toast.LENGTH_SHORT).show();
                    }
                })
                .addOnFailureListener(e -> {

                    Toast.makeText(this,
                            "Error: " + e.getMessage(),
                            Toast.LENGTH_LONG).show();

                });

        btnBack.setOnClickListener(v -> finish());
    }
}
