package com.greenyatra.app.ui;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.greenyatra.app.R;

public class SoilTypeActivity extends AppCompatActivity {

    ImageView imageSoil;
    Button btnAnalyzeSoil;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_soil_type);

        imageSoil = findViewById(R.id.imageSoil);
        btnAnalyzeSoil = findViewById(R.id.btnAnalyzeSoil);

        btnAnalyzeSoil.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // For now, just show dummy result
                Toast.makeText(SoilTypeActivity.this, "Analyzing soil... (Demo)", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
