package com.example.myapplication;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
public class MainActivity extends AppCompatActivity {
    Button Login, Register,search,DIAL;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        Login =(Button) findViewById(R.id.Login);
        Register =(Button)findViewById(R.id.Register);
        search=(Button)findViewById(R.id.search);
        Login.setOnClickListener(v -> {
            Intent intent = new Intent(
                    MainActivity.this,Login.class);
            startActivity(intent);
        });
        Register.setOnClickListener(v -> {
            Intent intent = new Intent(
                    MainActivity.this, RegisterActivity.class);
            startActivity(intent);
        });

    }
}
