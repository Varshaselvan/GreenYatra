package com.greenyatra.app.auth;

import android.content.Intent;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import com.android.volley.Request;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;
import com.greenyatra.app.R;

import org.json.JSONException;
import org.json.JSONObject;

public class ForgotPasswordActivity extends AppCompatActivity {

    private EditText mobileInput;
    private Button btnSendOtp;

    private static final String SEND_OTP_URL = "http://10.0.2.2:8080/auth/forgot-password/request-otp";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_forget_password);

        mobileInput = findViewById(R.id.editTextMobileForgot);
        btnSendOtp = findViewById(R.id.buttonSendOtpForgot);

        btnSendOtp.setOnClickListener(v -> {
            String phone = mobileInput.getText().toString().trim();
            if (phone.length() != 10) {
                mobileInput.setError("Enter valid phone");
                return;
            }
            sendOtp(phone);
        });
    }

    private void sendOtp(String phone) {
        JSONObject body = new JSONObject();
        try { body.put("phone", phone); } catch (JSONException ignored) {}

        JsonObjectRequest req = new JsonObjectRequest(
                Request.Method.POST,
                SEND_OTP_URL,
                body,
                res -> {
                    Intent i = new Intent(this, ResetPasswordActivity.class);
                    i.putExtra("phone", phone);
                    startActivity(i);
                },
                err -> Toast.makeText(this, "Failed to send OTP", Toast.LENGTH_LONG).show()
        );

        Volley.newRequestQueue(this).add(req);
    }
}
