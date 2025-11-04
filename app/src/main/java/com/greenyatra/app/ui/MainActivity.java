package com.greenyatra.app.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import com.greenyatra.app.R;

public class MainActivity extends AppCompatActivity {

    Button btnSoilType, btnDiseaseDetection, btnSmartIrrigation, btnCropPrices, btnMarketplace, btnMyField;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main); // Must match your layout filename

        // Bind buttons
        btnSoilType = findViewById(R.id.btnSoilType);
        btnDiseaseDetection = findViewById(R.id.btnDiseaseDetection);
        btnSmartIrrigation = findViewById(R.id.btnSmartIrrigation);
        btnCropPrices = findViewById(R.id.btnCropPrices);
        btnMarketplace = findViewById(R.id.btnMarketplace);
        btnMyField = findViewById(R.id.btnMyField);

        // Set click listeners
        btnSoilType.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, SoilTypeActivity.class)));

        btnDiseaseDetection.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, DiseaseDetectionActivity.class)));

        btnSmartIrrigation.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, SmartIrrigationActivity.class)));

        btnCropPrices.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, CropPricesActivity.class)));

        btnMarketplace.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, MarketplaceActivity.class)));

        btnMyField.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, MyFieldActivity.class)));
    }
}
