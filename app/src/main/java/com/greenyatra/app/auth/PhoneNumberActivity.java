package com.greenyatra.app.auth;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.android.volley.Request;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;
import com.greenyatra.app.R;

import org.json.JSONException;
import org.json.JSONObject;

public class PhoneNumberActivity extends AppCompatActivity {

    private EditText etPhone;
    private Button btnSendOtp;

    private static final String BASE_URL = "http://10.0.2.2:8080/auth/register/send-otp";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_phone_number);

        etPhone = findViewById(R.id.etPhone);
        btnSendOtp = findViewById(R.id.btnSendOtp);

        btnSendOtp.setOnClickListener(v -> {
            String phone = etPhone.getText().toString().trim();

            if (phone.length() != 10) {
                Toast.makeText(this, "Enter valid phone number", Toast.LENGTH_SHORT).show();
                return;
            }

            try {
                JSONObject requestBody = new JSONObject();
                requestBody.put("phone", phone);

                JsonObjectRequest request = new JsonObjectRequest(
                        Request.Method.POST,
                        BASE_URL,
                        requestBody,
                        response -> {
                            Toast.makeText(this, "OTP Sent", Toast.LENGTH_SHORT).show();

                            Intent i = new Intent(this, OtpVerificationActivity.class);
                            i.putExtra("phone", phone);
                            startActivity(i);
                        },
                        error ->
                                Toast.makeText(this, "Failed to send OTP", Toast.LENGTH_SHORT).show()
                );

                Volley.newRequestQueue(this).add(request);

            } catch (JSONException e) {
                e.printStackTrace();
            }
        });
    }
}
