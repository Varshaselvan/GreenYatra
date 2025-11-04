package com.greenyatra.weather;

import android.content.Context;
import android.os.AsyncTask;
import android.util.Log;
import android.widget.TextView;

import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Locale;

public class WeatherFetcher {

    // Replace this with your actual OpenWeatherMap API key
    private static final String API_KEY = "YOUR_OPENWEATHERMAP_API_KEY";

    public static void fetchWeather(Context context, String cityName, TextView tempView, TextView humidityView, TextView rainView) {
        new FetchWeatherTask(tempView, humidityView, rainView).execute(cityName);
    }

    private static class FetchWeatherTask extends AsyncTask<String, Void, String> {
        private final TextView tempView, humidityView, rainView;

        public FetchWeatherTask(TextView tempView, TextView humidityView, TextView rainView) {
            this.tempView = tempView;
            this.humidityView = humidityView;
            this.rainView = rainView;
        }

        @Override
        protected String doInBackground(String... params) {
            String city = params[0];
            try {
                String apiUrl = String.format(Locale.ENGLISH,
                        "https://api.openweathermap.org/data/2.5/weather?q=%s&appid=%s&units=metric",
                        city, API_KEY);

                URL url = new URL(apiUrl);
                HttpURLConnection connection = (HttpURLConnection) url.openConnection();
                connection.setRequestMethod("GET");

                BufferedReader reader = new BufferedReader(new InputStreamReader(connection.getInputStream()));
                StringBuilder result = new StringBuilder();
                String line;
                while ((line = reader.readLine()) != null) {
                    result.append(line);
                }
                reader.close();

                return result.toString();
            } catch (Exception e) {
                Log.e("WeatherFetcher", "Error fetching weather", e);
                return null;
            }
        }

        @Override
        protected void onPostExecute(String result) {
            if (result != null) {
                try {
                    JSONObject json = new JSONObject(result);
                    JSONObject main = json.getJSONObject("main");
                    double temp = main.getDouble("temp");
                    int humidity = main.getInt("humidity");
                    JSONObject rain = json.optJSONObject("rain");
                    String rainVolume = (rain != null) ? rain.optString("1h", "0 mm") : "0 mm";

                    tempView.setText((int) temp + "°C");
                    humidityView.setText("Humidity: " + humidity + "%");
                    rainView.setText("Rain: " + rainVolume);
                } catch (Exception e) {
                    Log.e("WeatherFetcher", "Error parsing weather data", e);
                }
            }
        }
    }
}
