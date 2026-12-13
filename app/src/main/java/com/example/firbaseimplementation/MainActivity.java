package com.example.firbaseimplementation;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.firestore.FirebaseFirestore;

import java.util.HashMap;
import java.util.Map;

public class MainActivity extends AppCompatActivity {

    EditText etRollNo, etName, etDepartment;
    Button btnSave, btnView;

    FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        db = FirebaseFirestore.getInstance();

        etRollNo = findViewById(R.id.etRollNo);
        etName = findViewById(R.id.etName);
        etDepartment = findViewById(R.id.etDepartment);

        btnSave = findViewById(R.id.btnSave);
        btnView = findViewById(R.id.btnView);

        btnSave.setOnClickListener(v -> {

            String rollNo = etRollNo.getText().toString().trim();
            String name = etName.getText().toString().trim();
            String department = etDepartment.getText().toString().trim();

            if (rollNo.isEmpty() || name.isEmpty() || department.isEmpty()) {
                Toast.makeText(this,
                        "Please fill all fields",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            Map<String, Object> student = new HashMap<>();

            student.put("rollNo", rollNo);
            student.put("name", name);
            student.put("department", department);

            db.collection("Students")
                    .document(rollNo)
                    .set(student)
                    .addOnSuccessListener(unused -> {

                        Toast.makeText(this,
                                "Student Data Saved Successfully!",
                                Toast.LENGTH_SHORT).show();

                    })
                    .addOnFailureListener(e -> {

                        Toast.makeText(this,
                                "Error: " + e.getMessage(),
                                Toast.LENGTH_LONG).show();

                    });
        });

        btnView.setOnClickListener(v -> {

            String rollNo = etRollNo.getText().toString().trim();

            if (rollNo.isEmpty()) {
                Toast.makeText(this,
                        "Enter Roll Number First",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            Intent intent = new Intent(
                    MainActivity.this,
                    ReceivedDataActivity.class
            );

            intent.putExtra("rollNo", rollNo);

            startActivity(intent);
        });
    }
}
