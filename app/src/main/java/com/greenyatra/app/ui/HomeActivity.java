package com.greenyatra.app.ui;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.PopupMenu;
import android.widget.TextView;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.greenyatra.app.R;
import com.greenyatra.language.LanguageManager;
import com.greenyatra.app.ui.CropPricesActivity;
import com.greenyatra.app.ui.DiseaseDetectionActivity;
import com.greenyatra.app.ui.GovtSchemesActivity;
import com.greenyatra.app.ui.SoilTypeActivity;
import com.greenyatra.app.ui.TaskActivity;
import com.greenyatra.weather.WeatherFetcher;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class HomeActivity extends AppCompatActivity {

    private TextView locationTextView, temperatureTextView, humidityTextView, rainTextView;
    private TextView alertTitleText, alertDescText;
    private Button alertButton, viewAllTasksButton, viewAllMarketPricesButton;
    private LinearLayout tasksLayout;
    private LanguageManager languageManager;
    private String userLocation = "Pune, Maharashtra";

    private List<String> supportedLanguages = Arrays.asList(
            "English", "Hindi", "Bengali", "Telugu", "Marathi",
            "Tamil", "Gujarati", "Urdu", "Kannada", "Odia", "Malayalam", "Punjabi"
    );

    private BottomNavigationView bottomNavigationView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        // Initialize views
        locationTextView = findViewById(R.id.text_location);
        temperatureTextView = findViewById(R.id.text_temperature);
        humidityTextView = findViewById(R.id.text_humidity);
        rainTextView = findViewById(R.id.text_rain);

        alertTitleText = findViewById(R.id.alert_title);
        alertDescText = findViewById(R.id.alert_description);
        alertButton = findViewById(R.id.alert_button);

        viewAllTasksButton = findViewById(R.id.view_all_tasks);
        tasksLayout = findViewById(R.id.tasks_layout);

        viewAllMarketPricesButton = findViewById(R.id.view_all_market_prices);

        languageManager = new LanguageManager(this);

        // Load user location; fallback default
        SharedPreferences prefs = getSharedPreferences("UserPrefs", MODE_PRIVATE);
        userLocation = prefs.getString("user_location", userLocation);
        locationTextView.setText(userLocation);

        // Fetch and display weather info
        WeatherFetcher.fetchWeather(this, userLocation, temperatureTextView, humidityTextView, rainTextView);

        setupLanguageDropdown();

        setupQuickActions();

        setupTasksSection();

        setupFarmingModules();

        setupMarketPricesSection();

        setupAlertSection();

        setupBottomNavigation();
    }

    private void setupLanguageDropdown() {
        TextView languageButton = findViewById(R.id.language_button);
        // Set saved language or default
        SharedPreferences prefs = getSharedPreferences("UserPrefs", MODE_PRIVATE);
        String savedLang = prefs.getString("lang", "English");
        languageButton.setText(savedLang);

        languageButton.setOnClickListener(v -> {
            PopupMenu popup = new PopupMenu(HomeActivity.this, v);
            for (String lang : supportedLanguages) {
                popup.getMenu().add(lang);
            }
            popup.setOnMenuItemClickListener(item -> {
                String selectedLang = item.getTitle().toString();
                languageButton.setText(selectedLang);
                languageManager.setLocale(selectedLang);
                SharedPreferences.Editor editor = getSharedPreferences("UserPrefs", MODE_PRIVATE).edit();
                editor.putString("lang", selectedLang);
                editor.apply();

                recreate();  // Reload activity to apply language change

                return true;
            });
            popup.show();
        });
    }

    private void setupQuickActions() {
        findViewById(R.id.btn_scan_disease).setOnClickListener(
                v -> startActivity(new Intent(this, DiseaseDetectionActivity.class))
        );
        findViewById(R.id.btn_test_soil).setOnClickListener(
                v -> startActivity(new Intent(this, SoilTypeActivity.class))
        );
        findViewById(R.id.btn_market_prices).setOnClickListener(
                v -> startActivity(new Intent(this, CropPricesActivity.class))
        );
        findViewById(R.id.btn_add_task).setOnClickListener(
                v -> startActivity(new Intent(this, TaskActivity.class))
        );
    }

    private void setupTasksSection() {
        // Example dummy tasks — please connect to your real task datasource
        List<Task> todayTasks = new ArrayList<>();
        todayTasks.add(new Task("Check irrigation system", true, Task.Priority.HIGH));
        todayTasks.add(new Task("Apply fertilizer", false, Task.Priority.MEDIUM));

        tasksLayout.removeAllViews();

        for (Task task : todayTasks) {
            CheckBox checkBox = new CheckBox(this);
            checkBox.setText(task.title);
            checkBox.setChecked(task.completed);

            switch (task.priority) {
                case HIGH:
                    checkBox.setTextColor(ContextCompat.getColor(this, R.color.priority_high));
                    break;
                case MEDIUM:
                    checkBox.setTextColor(ContextCompat.getColor(this, R.color.priority_medium));
                    break;
                case LOW:
                    checkBox.setTextColor(ContextCompat.getColor(this, R.color.priority_low));
                    break;
            }

            tasksLayout.addView(checkBox);
        }

        viewAllTasksButton.setOnClickListener(
                v -> startActivity(new Intent(this, TaskActivity.class))
        );
    }

    private void setupFarmingModules() {
        findViewById(R.id.card_disease_detection).setOnClickListener(
                v -> startActivity(new Intent(this, DiseaseDetectionActivity.class))
        );
        findViewById(R.id.card_soil_health).setOnClickListener(
                v -> startActivity(new Intent(this, SoilTypeActivity.class))
        );
        findViewById(R.id.card_market_price).setOnClickListener(
                v -> startActivity(new Intent(this, CropPricesActivity.class))
        );
        findViewById(R.id.card_govt_schemes).setOnClickListener(
                v -> startActivity(new Intent(this, GovtSchemesActivity.class))
        );
    }

    private void setupMarketPricesSection() {
        // For now, placeholder; hook actual market price list if available
        viewAllMarketPricesButton.setOnClickListener(
                v -> startActivity(new Intent(this, CropPricesActivity.class))
        );
    }

    private void setupAlertSection() {
        alertTitleText.setText(getString(R.string.aphid_infestation_risk));
        alertDescText.setText(getString(R.string.weather_conditions_favorable));
        alertButton.setOnClickListener(
                v -> {
                    // TODO: Implement prevention methods page
                }
        );
    }

    private void setupBottomNavigation() {
        bottomNavigationView = findViewById(R.id.bottom_navigation);
        bottomNavigationView.setSelectedItemId(R.id.nav_home);
        bottomNavigationView.setOnNavigationItemSelectedListener(item -> {
            switch (item.getItemId()) {
                case R.id.nav_home:
                    return true;
                case R.id.nav_analytics:
                    startActivity(new Intent(this, CropPricesActivity.class));
                    return true;
                case R.id.nav_market:
                    startActivity(new Intent(this, GovtSchemesActivity.class));
                    return true;
                case R.id.nav_tasks:
                    startActivity(new Intent(this, TaskActivity.class));
                    return true;
                case R.id.nav_profile:
                    // TODO: Add profile page intent
                    return true;
            }
            return false;
        });
    }

    // Dummy Task class used for demonstration
    private static class Task {
        String title;
        boolean completed;
        Priority priority;

        Task(String title, boolean completed, Priority priority) {
            this.title = title;
            this.completed = completed;
            this.priority = priority;
        }

        enum Priority {
            HIGH, MEDIUM, LOW
        }
    }
}
