package com.greenyatra.app.ui;

import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import com.greenyatra.app.R;

public class MyFieldActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_my_field);

        Toast.makeText(this, "My Field Info module opened (Demo)", Toast.LENGTH_SHORT).show();
    }
}
