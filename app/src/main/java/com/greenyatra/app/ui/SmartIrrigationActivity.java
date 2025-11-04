package com.greenyatra.app.ui;

import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import com.greenyatra.app.R;

public class SmartIrrigationActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_smart_irrigation);

        Toast.makeText(this, "Smart Irrigation module opened (Demo)", Toast.LENGTH_SHORT).show();
    }
}
