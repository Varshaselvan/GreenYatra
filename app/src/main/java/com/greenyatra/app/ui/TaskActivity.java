package com.greenyatra.app.ui;

import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.greenyatra.app.R;

public class TaskActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_task);  // Create this layout or use a placeholder layout
        Toast.makeText(this, "Task Module (Demo)", Toast.LENGTH_SHORT).show();
    }
}
