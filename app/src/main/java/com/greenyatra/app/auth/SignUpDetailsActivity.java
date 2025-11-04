package com.greenyatra.app.auth;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import com.greenyatra.app.R;

public class SignUpDetailsActivity extends AppCompatActivity {

    EditText edtName, edtPassword;
    Button btnComplete;

    String phone;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_signup_details);

        phone = getIntent().getStringExtra("phone");

        edtName = findViewById(R.id.edtName);
        edtPassword = findViewById(R.id.edtPassword);
        btnComplete = findViewById(R.id.btnComplete);

        btnComplete.setOnClickListener(v -> {
            String name = edtName.getText().toString().trim();
            String password = edtPassword.getText().toString().trim();

            if (name.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "All fields required!", Toast.LENGTH_SHORT).show();
                return;
            }

            // TODO: API call for final registration, then open HomeActivity
            Toast.makeText(this, "Registration completed: " + phone, Toast.LENGTH_SHORT).show();
        });
    }
}
