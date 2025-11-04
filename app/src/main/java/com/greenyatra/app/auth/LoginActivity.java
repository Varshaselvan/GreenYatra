package com.greenyatra.app.auth;

import android.content.Intent;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import com.android.volley.Request;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;
import com.greenyatra.app.R;
import com.greenyatra.app.util.TokenManager;
import com.greenyatra.app.ui.HomeActivity;

import org.json.JSONException;
import org.json.JSONObject;

public class LoginActivity extends AppCompatActivity {

    private EditText editTextPhone, editTextPassword;
    private Button buttonLogin;
    private TextView textForgotPassword, textSignup;

    private static final String LOGIN_URL = "http://10.0.2.2:8080/auth/login";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        editTextPhone = findViewById(R.id.loginPhone);
        editTextPassword = findViewById(R.id.loginPassword);
        buttonLogin = findViewById(R.id.buttonLogin);
        textForgotPassword = findViewById(R.id.textForgotPassword);
        textSignup = findViewById(R.id.textSignup);

        textSignup.setOnClickListener(v ->
                startActivity(new Intent(this, SignupStep1Activity.class)));

        textForgotPassword.setOnClickListener(v ->
                startActivity(new Intent(this, ForgotPasswordActivity.class)));

        buttonLogin.setOnClickListener(v -> {
            if (!validateInputs()) return;
            loginRequest();
        });
    }

    private boolean validateInputs() {
        String phone = editTextPhone.getText().toString().trim();
        String password = editTextPassword.getText().toString();

        if (phone.isEmpty() || phone.length() != 10) {
            editTextPhone.setError("Enter 10-digit phone");
            return false;
        }
        if (password.isEmpty()) {
            editTextPassword.setError("Enter password");
            return false;
        }
        return true;
    }

    private void loginRequest() {
        String phone = editTextPhone.getText().toString().trim();
        String password = editTextPassword.getText().toString();

        JSONObject body = new JSONObject();
        try {
            body.put("phone", phone);
            body.put("password", password);
        } catch (JSONException ignored) {}

        buttonLogin.setEnabled(false);

        JsonObjectRequest request = new JsonObjectRequest(
                Request.Method.POST,
                LOGIN_URL,
                body,
                response -> {
                    buttonLogin.setEnabled(true);
                    try {
                        String token = response.getString("token");
                        TokenManager.saveToken(this, token);

                        Toast.makeText(this, "Login Successful", Toast.LENGTH_SHORT).show();
                        startActivity(new Intent(this, HomeActivity.class));
                        finishAffinity();

                    } catch (JSONException e) {
                        Toast.makeText(this, "Token error", Toast.LENGTH_LONG).show();
                    }
                },
                error -> {
                    buttonLogin.setEnabled(true);
                    Toast.makeText(this, "Invalid credentials", Toast.LENGTH_LONG).show();
                });

        Volley.newRequestQueue(this).add(request);
    }
}
