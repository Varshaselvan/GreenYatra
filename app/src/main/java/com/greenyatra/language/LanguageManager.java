package com.greenyatra.language;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.os.Build;

import java.util.Locale;

public class LanguageManager {

    private final Context context;
    private static final String PREFS_NAME = "UserPrefs";
    private static final String KEY_LANG = "lang";

    public LanguageManager(Context context) {
        this.context = context;
    }

    public void setLocale(String languageName) {
        Locale locale = getLocaleFromName(languageName);
        Locale.setDefault(locale);

        Configuration config = new Configuration();
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
            config.setLocale(locale);
            context.createConfigurationContext(config);
        } else {
            config.locale = locale;
            context.getResources().updateConfiguration(config, context.getResources().getDisplayMetrics());
        }

        SharedPreferences.Editor editor = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE).edit();
        editor.putString(KEY_LANG, languageName);
        editor.apply();
    }

    public String getSavedLanguage() {
        SharedPreferences prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        return prefs.getString(KEY_LANG, "English");
    }

    private Locale getLocaleFromName(String languageName) {
        switch (languageName.toLowerCase()) {
            case "hindi":
                return new Locale("hi");
            case "bengali":
                return new Locale("bn");
            case "telugu":
                return new Locale("te");
            case "marathi":
                return new Locale("mr");
            case "tamil":
                return new Locale("ta");
            case "gujarati":
                return new Locale("gu");
            case "urdu":
                return new Locale("ur");
            case "kannada":
                return new Locale("kn");
            case "odia":
                return new Locale("or");
            case "malayalam":
                return new Locale("ml");
            case "punjabi":
                return new Locale("pa");
            case "english":
            default:
                return Locale.ENGLISH;
        }
    }
}
