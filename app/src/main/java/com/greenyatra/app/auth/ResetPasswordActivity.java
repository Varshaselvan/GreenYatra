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

public class ResetPasswordActivity extends AppCompatActivity {

    private EditText otpInput, newPwInput, confirmPwInput;
    private Button btnReset;
    private String phone;

    private static final String RESET_URL = "http://10.0.2.2:8080/auth/forgot-password/reset";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reset_password);

        phone = getIntent().getStringExtra("phone");

        otpInput = findViewById(R.id.editTextOtpReset);
        newPwInput = findViewById(R.id.editTextNewPassword);
        confirmPwInput = findViewById(R.id.editTextConfirmNewPassword);
        btnReset = findViewById(R.id.buttonResetPassword);

        btnReset.setOnClickListener(v -> {
            if (!validate()) return;
            resetPassword();
        });
    }

    private boolean validate() {
        String otp = otpInput.getText().toString().trim();
        String pw = newPwInput.getText().toString();
        String pw2 = confirmPwInput.getText().toString();

        if (otp.isEmpty() || otp.length() != 4) {
            otpInput.setError("Enter valid OTP");
            return false;
        }
        if (pw.length() < 8) {
            newPwInput.setError("8+ characters required");
            return false;
        }
        if (!pw.equals(pw2)) {
            confirmPwInput.setError("Passwords do not match");
            return false;
        }
        return true;
    }

    private void resetPassword() {
        JSONObject body = new JSONObject();
        try {
            body.put("phone", phone);
            body.put("otp", otpInput.getText().toString().trim());
            body.put("newPassword", newPwInput.getText().toString());
        } catch (JSONException ignored) {}

        JsonObjectRequest req = new JsonObjectRequest(
                Request.Method.POST,
                RESET_URL,
                body,
                res -> {
                    Toast.makeText(this, "Password changed successfully", Toast.LENGTH_SHORT).show();
                    startActivity(new Intent(this, LoginActivity.class));
                    finishAffinity();
                },
                err -> Toast.makeText(this, "Failed to reset password", Toast.LENGTH_LONG).show()
        );
        Volley.newRequestQueue(this).add(req);
    }
}
