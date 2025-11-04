package com.greenyatra.app.auth;

import android.content.Intent;
import android.os.Bundle;
import android.util.Patterns;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Request;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;
import com.greenyatra.app.R;

import org.json.JSONException;
import org.json.JSONObject;

public class SignupStep1Activity extends AppCompatActivity {

    private EditText editTextName, editTextEmail, editTextPhone, editTextPassword, editTextConfirmPassword;
    private Button buttonNext, buttonBack;

    private static final String REQUEST_OTP_URL = "http://10.0.2.2:8080/auth/register/request-otp";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_signup_step1);

        editTextName = findViewById(R.id.editTextName);
        editTextEmail = findViewById(R.id.editTextEmail);
        editTextPhone = findViewById(R.id.editTextPhone);
        editTextPassword = findViewById(R.id.editTextPassword);
        editTextConfirmPassword = findViewById(R.id.editTextConfirmPassword);

        buttonNext = findViewById(R.id.buttonNext);
        buttonBack = findViewById(R.id.buttonBack);

        buttonBack.setOnClickListener(v -> finish());

        buttonNext.setOnClickListener(v -> {
            if (!validateInputs()) return;
            requestOtpAndProceed();
        });
    }

    private boolean validateInputs() {
        String phone = editTextPhone.getText().toString().trim();
        String email = editTextEmail.getText().toString().trim();
        String pw = editTextPassword.getText().toString();
        String pw2 = editTextConfirmPassword.getText().toString();

        if (phone.isEmpty() || phone.length() != 10) {
            editTextPhone.setError("Enter valid 10-digit phone");
            return false;
        }

        if (!email.isEmpty() && !Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            editTextEmail.setError("Invalid Email");
            return false;
        }

        if (!isValidPassword(pw)) {
            editTextPassword.setError("Weak password");
            return false;
        }

        if (!pw.equals(pw2)) {
            editTextConfirmPassword.setError("Does not match");
            return false;
        }

        return true;
    }

    private boolean isValidPassword(String pw) {
        return pw != null && pw.length() >= 8;
    }

    private void requestOtpAndProceed() {
        buttonNext.setEnabled(false);

        String phone = editTextPhone.getText().toString().trim();

        JSONObject body = new JSONObject();
        try {
            body.put("phone", phone);
        } catch (JSONException e) {
            e.printStackTrace();
            buttonNext.setEnabled(true);
            return;
        }

        Toast.makeText(this, "Requesting OTP…", Toast.LENGTH_SHORT).show();

        JsonObjectRequest req = new JsonObjectRequest(
                Request.Method.POST,
                REQUEST_OTP_URL,
                body,
                res -> {
                    buttonNext.setEnabled(true);

                    Intent i = new Intent(this, OtpVerificationActivity.class);
                    i.putExtra("phone", phone);
                    i.putExtra("name", editTextName.getText().toString().trim());
                    i.putExtra("email", editTextEmail.getText().toString().trim());
                    i.putExtra("password", editTextPassword.getText().toString());
                    startActivity(i);
                },
                err -> {
                    buttonNext.setEnabled(true);
                    Toast.makeText(this, "OTP Failed", Toast.LENGTH_LONG).show();
                }
        );

        Volley.newRequestQueue(this).add(req);
    }
}
