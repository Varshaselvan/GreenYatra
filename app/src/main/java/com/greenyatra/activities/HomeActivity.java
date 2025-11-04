package com.greenyatra.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.*;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.greenyatra.app.R;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class HomeActivity extends AppCompatActivity {

    private TextView textLocation, textTemperature, textHumidity, textRain;
    private TextView languageButton;
    private Button btnScanDisease, btnTestSoil, btnMarketPrices, btnAddTask;
    private LinearLayout tasksLayout;
    private Button btnViewAllTasks;
    private Button btnDiseaseDetection, btnSoilHealth, btnMarketPricesModule, btnGovtSchemes;
    private LinearLayout marketPricesLayout;
    private Button btnViewAllMarketPrices;
    private TextView alertTitle, alertDescription;
    private Button alertButton;
    private BottomNavigationView bottomNavigation;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        textLocation = findViewById(R.id.text_location);
        textTemperature = findViewById(R.id.text_temperature);
        textHumidity = findViewById(R.id.text_humidity);
        textRain = findViewById(R.id.text_rain);
        languageButton = findViewById(R.id.language_button);

        btnScanDisease = findViewById(R.id.btn_scan_disease);
        btnTestSoil = findViewById(R.id.btn_test_soil);
        btnMarketPrices = findViewById(R.id.btn_market_prices);
        btnAddTask = findViewById(R.id.btn_add_task);
        tasksLayout = findViewById(R.id.tasks_layout);
        btnViewAllTasks = findViewById(R.id.view_all_tasks);
        btnDiseaseDetection = findViewById(R.id.card_disease_detection);
        btnSoilHealth = findViewById(R.id.card_soil_health);
        btnMarketPricesModule = findViewById(R.id.card_market_price);
        btnGovtSchemes = findViewById(R.id.card_govt_schemes);
        marketPricesLayout = findViewById(R.id.market_prices_layout);
        btnViewAllMarketPrices = findViewById(R.id.view_all_market_prices);
        alertTitle = findViewById(R.id.alert_title);
        alertDescription = findViewById(R.id.alert_description);
        alertButton = findViewById(R.id.alert_button);
        bottomNavigation = findViewById(R.id.bottom_navigation);

        clearAllFields();
        setupListeners();
    }

    private void clearAllFields() {
        // No default values; ready for data from backend/db/api later.
        textLocation.setText("");
        textTemperature.setText("");
        textHumidity.setText("");
        textRain.setText("");
        tasksLayout.removeAllViews();
        marketPricesLayout.removeAllViews();
        alertDescription.setText("");
    }

    private void setupListeners() {
        languageButton.setOnClickListener(v -> {
            // Implement language changing logic here (API/localization ready)
            // For now, show a message
            Toast.makeText(this, "Language change coming soon", Toast.LENGTH_SHORT).show();
        });

        btnScanDisease.setOnClickListener(v -> startActivity(new Intent(this, DiseaseDetectionActivity.class)));
        btnTestSoil.setOnClickListener(v -> startActivity(new Intent(this, SoilTypeActivity.class)));
        btnMarketPrices.setOnClickListener(v -> startActivity(new Intent(this, MarketplaceActivity.class)));
        btnAddTask.setOnClickListener(v -> startActivity(new Intent(this, TaskActivity.class)));

        btnViewAllTasks.setOnClickListener(v -> startActivity(new Intent(this, TaskActivity.class)));

        btnDiseaseDetection.setOnClickListener(v -> startActivity(new Intent(this, DiseaseDetectionActivity.class)));
        btnSoilHealth.setOnClickListener(v -> startActivity(new Intent(this, SoilHealthActivity.class)));
        btnMarketPricesModule.setOnClickListener(v -> startActivity(new Intent(this, MarketplaceActivity.class)));
        btnGovtSchemes.setOnClickListener(v -> startActivity(new Intent(this, GovtSchemesActivity.class)));

        btnViewAllMarketPrices.setOnClickListener(v -> startActivity(new Intent(this, MarketplaceActivity.class)));

        alertButton.setOnClickListener(v ->
                // For now, open alert/precaution info or a dialog
                new AlertDialog.Builder(this)
                        .setTitle("Prevention Methods")
                        .setMessage("Will be available once prevention API/back-end is connected.")
                        .setPositiveButton("OK", null)
                        .show()
        );

        bottomNavigation.setOnNavigationItemSelectedListener(item -> {
            switch (item.getItemId()) {
                case R.id.nav_home:
                    return true;
                case R.id.nav_tasks:
                    startActivity(new Intent(this, TaskActivity.class));
                    return true;
                case R.id.nav_market:
                    startActivity(new Intent(this, MarketplaceActivity.class));
                    return true;
                case R.id.nav_profile:
                    startActivity(new Intent(this, ProfileActivity.class));
                    return true;
            }
            return false;
        });
    }

    // When you connect backend or API, call these update methods:
    public void updateWeather(String location, String temp, String humidity, String rain) {
        textLocation.setText(location);
        textTemperature.setText(temp);
        textHumidity.setText(humidity);
        textRain.setText(rain);
    }

    public void showTaskList(java.util.List<String> tasks) {
        tasksLayout.removeAllViews();
        for (String t : tasks) {
            CheckBox cb = new CheckBox(this);
            cb.setText(t);
            tasksLayout.addView(cb);
        }
    }

    public void showMarketPrices(java.util.List<String> prices) {
        marketPricesLayout.removeAllViews();
        for (String priceInfo : prices) {
            TextView tv = new TextView(this);
            tv.setText(priceInfo);
            marketPricesLayout.addView(tv);
        }
    }

    public void showAlert(String title, String desc) {
        alertTitle.setText(title);
        alertDescription.setText(desc);
    }
}
