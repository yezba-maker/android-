
package com.example.myapplication;

import android.app.SearchManager;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class RegisterActivity extends AppCompatActivity {

    EditText FullName, StudentId, Phone, Email;
    Button register, search;
    TextView txtDisplay;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        FullName = findViewById(R.id.FullName);
        StudentId = findViewById(R.id.StudentId);
        Phone = findViewById(R.id.Phone);
        Email = findViewById(R.id.Email);
        register = findViewById(R.id.btnRegister);
        search = findViewById(R.id.btnSearch);
        txtDisplay = findViewById(R.id.txtDisplay);
        register.setOnClickListener(v -> {

            // Read data when Register button is clicked
            String Fullname = FullName.getText().toString();
            String studentId = StudentId.getText().toString();
            String phone = Phone.getText().toString();
            String email = Email.getText().toString();

//            // Check empty fields
//            if (Fullname.isEmpty() || studentId.isEmpty()
//                    || phone.isEmpty() || email.isEmpty()) {
//
//                Toast.makeText(
//                        RegisterActivity.this,
//                        "Please fill all fields",
//                        Toast.LENGTH_SHORT
//                ).show();
//
//                return;
//            }

            // Open DisplayActivity2
            Intent intent = new Intent(
                    RegisterActivity.this,
                    DisplayActivity2.class);

            // Send student information
            intent.putExtra("Fullname", Fullname);
            intent.putExtra("studentId", studentId);
            intent.putExtra("phone", phone);
            intent.putExtra("email", email);

            startActivity(intent);
        });

        search.setOnClickListener(v -> {
            String query = "software engineering";

            // Create the web search intent
            Intent i = new Intent(Intent.ACTION_WEB_SEARCH);

            // Pass the query using SearchManager.QUERY or the "query" key
            i.putExtra(SearchManager.QUERY, query);
            startActivity(i);


        });


    }
}

