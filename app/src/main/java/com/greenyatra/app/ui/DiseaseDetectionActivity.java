package com.greenyatra.app.ui;

import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import com.greenyatra.app.R;

public class DiseaseDetectionActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_disease_detection);

        Toast.makeText(this, "Disease Detection module opened (Demo)", Toast.LENGTH_SHORT).show();
    }
}
