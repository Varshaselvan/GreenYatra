package com.greenyatra.app.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.greenyatra.app.R;

public class LanguageSelectionActivity extends AppCompatActivity {

    private Spinner languageSpinner;
    private Button btnContinue;
    private String selectedLanguage = "";

    private final String[] languages = {
            "English",
            "हिन्दी (Hindi)",
            "मराठी (Marathi)",
            "తెలుగు (Telugu)",
            "தமிழ் (Tamil)",
            "বাংলা (Bengali)",
            "ગુજરાતી (Gujarati)",
            "ಕನ್ನಡ (Kannada)",
            "ଓଡ଼ିଆ (Odia)",
            "ਪੰਜਾਬੀ (Punjabi)",
            "മലയാളം (Malayalam)"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_language_selection);

        languageSpinner = findViewById(R.id.languageSpinner);
        btnContinue = findViewById(R.id.btnContinue);

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, languages);
        languageSpinner.setAdapter(adapter);

        languageSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                selectedLanguage = languages[position];
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                selectedLanguage = "";
            }
        });

        btnContinue.setOnClickListener(v -> {
            if (!selectedLanguage.isEmpty()) {
                // Save or apply the language here
                Toast.makeText(LanguageSelectionActivity.this, "Selected: " + selectedLanguage, Toast.LENGTH_SHORT).show();
                // Proceed to onboarding
                startActivity(new Intent(LanguageSelectionActivity.this, OnboardingActivity.class));
                finish();
            } else {
                Toast.makeText(LanguageSelectionActivity.this, "Please select a language", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
