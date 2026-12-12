package com.example.firbaseimplementation;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

public class ReceivedDataActivity extends AppCompatActivity {

    TextView tvRollNo, tvName, tvDepartment;
    Button btnBack;

    DatabaseReference databaseRef;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_received);

        tvRollNo = findViewById(R.id.tvRollNo);
        tvName = findViewById(R.id.tvName);
        tvDepartment = findViewById(R.id.tvDepartment);
        btnBack = findViewById(R.id.btnBack);

        String rollNo = getIntent().getStringExtra("rollNo");

        databaseRef = FirebaseDatabase.getInstance(
                "https://firbase-implementation-default-rtdb.asia-southeast1.firebasedatabase.app"
        ).getReference("Students");

        databaseRef.child(rollNo)
                .addListenerForSingleValueEvent(new ValueEventListener() {

                    @Override
                    public void onDataChange(DataSnapshot snapshot) {

                        if (snapshot.exists()) {

                            Student student = snapshot.getValue(Student.class);

                            if (student != null) {
                                tvRollNo.setText("Roll Number: " + student.getRollNo());
                                tvName.setText("Student Name: " + student.getName());
                                tvDepartment.setText("Department: " + student.getDepartment());
                            }

                        } else {
                            Toast.makeText(ReceivedDataActivity.this,
                                    "Student data not found",
                                    Toast.LENGTH_SHORT).show();
                        }
                    }

                    @Override
                    public void onCancelled(DatabaseError error) {
                        Toast.makeText(ReceivedDataActivity.this,
                                error.getMessage(),
                                Toast.LENGTH_SHORT).show();
                    }
                });
        btnBack.setOnClickListener(v -> finish());
    }
}
