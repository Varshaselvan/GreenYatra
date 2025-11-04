package com.greenyatra.app.ui;

import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.greenyatra.app.R;

public class GovtSchemesActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_govt_schemes);  // Create this layout or use a simple default
        Toast.makeText(this, "Government Schemes Module (Demo)", Toast.LENGTH_SHORT).show();
    }
}
