package com.greenyatra.app.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.greenyatra.app.R;

public class DashboardActivity extends AppCompatActivity {

    TextView weatherInfo;
    Button voiceAssistantButton;
    ImageView languageIcon;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        weatherInfo = findViewById(R.id.weatherInfo);
        voiceAssistantButton = findViewById(R.id.voiceAssistantButton);
        languageIcon = findViewById(R.id.languageIcon);

        // Dummy weather data — will add real logic later
        weatherInfo.setText("28°C, Sunny\nNashik, MH");

        voiceAssistantButton.setOnClickListener(v -> {
            // TODO: Launch voice assistant module
        });

        languageIcon.setOnClickListener(v -> {
            startActivity(new Intent(DashboardActivity.this, LanguageSelectionActivity.class));
        });
    }
}
