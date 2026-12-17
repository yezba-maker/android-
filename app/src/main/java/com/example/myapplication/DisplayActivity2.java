
package com.example.myapplication;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class DisplayActivity2 extends AppCompatActivity {

    TextView FullName, StudentId, Phone, Email;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_display2);
        FullName = findViewById(R.id.txtFullName);
        StudentId = findViewById(R.id.txtStudentId);
        Phone = findViewById(R.id.txtPhone);
        Email = findViewById(R.id.txtEmail);

        // Receive Data
        String Fullname = getIntent().getStringExtra("Fullname");
        String studentId = getIntent().getStringExtra("studentId");
        String phone = getIntent().getStringExtra("phone");
        String email = getIntent().getStringExtra("email");

        // Display Data
        FullName.setText("Full Name: " + Fullname);
        StudentId.setText("Student ID: " + studentId);
        Phone.setText("Phone: " + phone);
        Email.setText("Email: " + email);
    }
}
