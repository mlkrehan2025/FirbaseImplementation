package com.example.firbaseimplementation;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import android.content.Intent;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public class MainActivity extends AppCompatActivity {

    EditText etName, etSection;
    Button btnSave, btnView;

    FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        db = FirebaseFirestore.getInstance();

        etName = findViewById(R.id.etName);
        etSection = findViewById(R.id.etSection);

        btnSave = findViewById(R.id.btnSave);
        btnView = findViewById(R.id.btnView);

        btnSave.setOnClickListener(v -> saveStudent());

        btnView.setOnClickListener(v -> {
            Intent intent = new Intent(
                    MainActivity.this,
                    ReceivedDataActivity.class
            );
            startActivity(intent);
        });


    }

    private void saveStudent() {

        String name = etName.getText().toString().trim();
        String section = etSection.getText().toString().trim();

        // Validate input fields
        if (name.isEmpty() || section.isEmpty()) {

            Toast.makeText(this,
                    "Please fill all fields",
                    Toast.LENGTH_SHORT).show();

            return;
        }

        btnSave.setEnabled(false);

        DocumentReference counterRef = db.collection("counters")
                .document("studentCounter");

        db.runTransaction(transaction -> {

            DocumentSnapshot snapshot = transaction.get(counterRef);

            long currentCount = 0;

            if (snapshot.exists() && snapshot.getLong("count") != null) {
                currentCount = snapshot.getLong("count");
            }

            long nextCount = currentCount + 1;


            String documentId = String.format(
                    Locale.US,
                    "Student-%02d",
                    nextCount
            );


            Map<String, Object> student = new HashMap<>();
            student.put("name", name);
            student.put("section", section);


            DocumentReference studentRef = db.collection("students")
                    .document(documentId);

            transaction.set(studentRef, student);


            Map<String, Object> counter = new HashMap<>();
            counter.put("count", nextCount);

            transaction.set(counterRef, counter);

            return documentId;

        }).addOnSuccessListener(documentId -> {

            Toast.makeText(this,
                    "Student Saved Successfully! ID: " + documentId,
                    Toast.LENGTH_LONG).show();


            etName.setText("");
            etSection.setText("");

            btnSave.setEnabled(true);

        }).addOnFailureListener(e -> {

            Toast.makeText(this,
                    "Error: " + e.getMessage(),
                    Toast.LENGTH_LONG).show();

            btnSave.setEnabled(true);
        });
    }
}
