package com.greenyatra.app.auth;

import android.content.Intent;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

import com.greenyatra.app.R;
import com.android.volley.Request;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONException;
import org.json.JSONObject;

public class OtpVerificationActivity extends AppCompatActivity {

    EditText otp1, otp2, otp3, otp4, otp5, otp6;
    Button btnVerifyOtp;
    String phone, name, email, password;

    private static final String VERIFY_URL = "http://10.0.2.2:8080/auth/register/verify-otp";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_otp_verification);

        phone = getIntent().getStringExtra("phone");
        name = getIntent().getStringExtra("name");
        email = getIntent().getStringExtra("email");
        password = getIntent().getStringExtra("password");

        otp1 = findViewById(R.id.otp1).findViewById(R.id.otpEditText);
        otp2 = findViewById(R.id.otp2).findViewById(R.id.otpEditText);
        otp3 = findViewById(R.id.otp3).findViewById(R.id.otpEditText);
        otp4 = findViewById(R.id.otp4).findViewById(R.id.otpEditText);
        otp5 = findViewById(R.id.otp5).findViewById(R.id.otpEditText);
        otp6 = findViewById(R.id.otp6).findViewById(R.id.otpEditText);

        btnVerifyOtp = findViewById(R.id.btnVerifyOtp);

        btnVerifyOtp.setOnClickListener(v -> verifyOtp());
    }

    private void verifyOtp() {
        String otp = otp1.getText().toString() +
                otp2.getText().toString() +
                otp3.getText().toString() +
                otp4.getText().toString() +
                otp5.getText().toString() +
                otp6.getText().toString();

        if (otp.length() != 6) {
            Toast.makeText(this, "Enter full OTP", Toast.LENGTH_SHORT).show();
            return;
        }

        JSONObject body = new JSONObject();
        try {
            body.put("phone", phone);
            body.put("otp", otp);
        } catch (JSONException ignored) {}

        JsonObjectRequest req = new JsonObjectRequest(
                Request.Method.POST,
                VERIFY_URL,
                body,
                res -> {
                    Toast.makeText(this, "OTP Verified ✅", Toast.LENGTH_SHORT).show();
                    Intent i = new Intent(this, SignupStep2Activity.class);
                    i.putExtra("phone", phone);
                    i.putExtra("name", name);
                    i.putExtra("email", email);
                    i.putExtra("password", password);
                    startActivity(i);
                },
                err -> Toast.makeText(this, "Invalid OTP!", Toast.LENGTH_SHORT).show()
        );

        Volley.newRequestQueue(this).add(req);
    }
}
