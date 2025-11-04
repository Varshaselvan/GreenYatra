package com.greenyatra.app.auth;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.greenyatra.app.R;

public class SignupStep2Activity extends AppCompatActivity {

    EditText editTextAge, editTextFatherName, editTextAdditionalMobile,
            editTextHouseAddress, editTextVillage, editTextPincode;
    Spinner spinnerState, spinnerCountry;
    Button buttonBack, buttonNext;

    String[] indiaStates = {
            "Select State", "Andhra Pradesh", "Arunachal Pradesh", "Assam", "Bihar",
            "Chhattisgarh", "Goa", "Gujarat", "Haryana", "Himachal Pradesh",
            "Jharkhand", "Karnataka", "Kerala", "Madhya Pradesh", "Maharashtra",
            "Manipur", "Meghalaya", "Mizoram", "Nagaland", "Odisha",
            "Punjab", "Rajasthan", "Sikkim", "Tamil Nadu", "Telangana",
            "Tripura", "Uttar Pradesh", "Uttarakhand", "West Bengal"
    };

    String[] countries = {
            "India", "Nepal", "Bangladesh", "Sri Lanka", "Pakistan"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_signup_step2);

        initViews();
        setupSpinners();
        handleActions();
    }

    private void initViews() {
        editTextAge = findViewById(R.id.editTextAge);
        editTextFatherName = findViewById(R.id.editTextFatherName);
        editTextAdditionalMobile = findViewById(R.id.editTextAdditionalMobile);
        editTextHouseAddress = findViewById(R.id.editTextHouseAddress);
        editTextVillage = findViewById(R.id.editTextVillage);
        editTextPincode = findViewById(R.id.editTextPincode);

        spinnerState = findViewById(R.id.spinnerState);
        spinnerCountry = findViewById(R.id.spinnerCountry);

        buttonBack = findViewById(R.id.buttonBack);
        buttonNext = findViewById(R.id.buttonNext);
    }

    private void setupSpinners() {
        ArrayAdapter<String> stateAdapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_dropdown_item, indiaStates);
        spinnerState.setAdapter(stateAdapter);

        ArrayAdapter<String> countryAdapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_dropdown_item, countries);
        spinnerCountry.setAdapter(countryAdapter);

        spinnerCountry.setSelection(0); // Default India
    }

    private void handleActions() {
        buttonBack.setOnClickListener(v -> onBackPressed());

        buttonNext.setOnClickListener(v -> {
            if (!validateInputs()) return;

            // Pass data to Step 3
            Intent intent = new Intent(SignupStep2Activity.this, SignupStep3Activity.class);

            intent.putExtra("age", editTextAge.getText().toString());
            intent.putExtra("fatherName", editTextFatherName.getText().toString());
            intent.putExtra("state", spinnerState.getSelectedItem().toString());
            intent.putExtra("country", spinnerCountry.getSelectedItem().toString());
            intent.putExtra("additionalMobile", editTextAdditionalMobile.getText().toString());
            intent.putExtra("address", editTextHouseAddress.getText().toString());
            intent.putExtra("village", editTextVillage.getText().toString());
            intent.putExtra("pincode", editTextPincode.getText().toString());

            startActivity(intent);
        });
    }

    private boolean validateInputs() {
        if (TextUtils.isEmpty(editTextAge.getText())) {
            editTextAge.setError("Required");
            return false;
        }

        if (spinnerState.getSelectedItemPosition() == 0) {
            Toast.makeText(this, "Please select your state", Toast.LENGTH_SHORT).show();
            return false;
        }

        if (TextUtils.isEmpty(editTextVillage.getText())) {
            editTextVillage.setError("Required");
            return false;
        }

        if (TextUtils.isEmpty(editTextPincode.getText())) {
            editTextPincode.setError("Required");
            return false;
        }

        return true;
    }
}
