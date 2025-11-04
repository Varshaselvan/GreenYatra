package com.greenyatra.activities;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.greenyatra.app.R;

import java.util.Locale;

public class LanguageSelectionActivity extends AppCompatActivity {

    private static final String PREFS_NAME = "app_prefs";
    private static final String KEY_LANG = "app_lang";

    private String[] languages = {"English", "Hindi", "Kannada", "Tamil", "Malayalam"};
    private String[] languageCodes = {"en", "hi", "kn", "ta", "ml"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Directly show language selection dialog on activity start
        showLanguageSelectionDialog();
    }

    private void showLanguageSelectionDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Select Language");
        builder.setItems(languages, new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                setLocale(languageCodes[which]);
                Toast.makeText(LanguageSelectionActivity.this, "Language changed to " + languages[which], Toast.LENGTH_SHORT).show();
                // You can finish activity or restart app here to apply change
                finish();
            }
        });
        builder.show();
    }

    private void setLocale(String langCode) {
        // Save language choice to SharedPreferences
        SharedPreferences prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);
        prefs.edit().putString(KEY_LANG, langCode).apply();

        // Change app locale
        Locale locale = new Locale(langCode);
        Locale.setDefault(locale);
        Configuration config = getResources().getConfiguration();
        config.setLocale(locale);
        getResources().updateConfiguration(config, getResources().getDisplayMetrics());
    }

    // Helper method to apply saved locale in activities before setContentView()
    public static void applyLocale(SharedPreferences prefs) {
        String langCode = prefs.getString(KEY_LANG, "en"); // default English
        Locale locale = new Locale(langCode);
        Locale.setDefault(locale);
        Configuration config = new Configuration();
        config.setLocale(locale);
    }
}