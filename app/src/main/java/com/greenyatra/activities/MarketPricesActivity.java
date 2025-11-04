package com.greenyatra.activities;

import android.os.Bundle;
import android.view.View;
import android.widget.*;
        import androidx.appcompat.app.AppCompatActivity;
import com.greenyatra.app.R;
import java.util.*;

public class MarketPricesActivity extends AppCompatActivity {

    private Spinner spinnerDistrict;
    private TextView textDateInfo, textNoMarkets, textPriceIncreased, textPriceDecreased, textNoRecentChecks;
    private LinearLayout layoutMarketPrices, layoutSummary, layoutRecentPriceChecks;

    // Mock data for demonstration; you will connect to backend/API later
    private final String[] districts = {"Select District", "Chennai", "Bangalore", "Delhi", "Mumbai"};
    private final List<MarketPrice> marketPrices = new ArrayList<>();
    private final List<String> recentPriceChecks = new ArrayList<>();
    private int numIncreases = 0, numDecreases = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_market_prices);

        spinnerDistrict = findViewById(R.id.spinnerDistrict);
        textDateInfo = findViewById(R.id.textDateInfo);
        textNoMarkets = findViewById(R.id.textNoMarkets);
        textPriceIncreased = findViewById(R.id.textPriceIncreased);
        textPriceDecreased = findViewById(R.id.textPriceDecreased);
        layoutMarketPrices = findViewById(R.id.layoutMarketPrices);
        layoutSummary = findViewById(R.id.layoutSummary);
        layoutRecentPriceChecks = findViewById(R.id.layoutRecentPriceChecks);
        textNoRecentChecks = findViewById(R.id.textNoRecentChecks);

        setupDistrictSpinner();
    }

    private void setupDistrictSpinner() {
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, districts);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerDistrict.setAdapter(adapter);
        spinnerDistrict.setSelection(0);

        spinnerDistrict.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                if (position > 0) {
                    String selectedDistrict = districts[position];
                    loadMarketData(selectedDistrict);
                } else {
                    showNoMarketData();
                }
            }
            @Override
            public void onNothingSelected(AdapterView<?> parent) { }
        });
    }

    private void loadMarketData(String district) {
        // Reset views and counters
        layoutMarketPrices.removeAllViews();
        numIncreases = 0;
        numDecreases = 0;

        // TODO: Replace this with API/backend data fetching for market prices
        // --- Begin mock data ---
        marketPrices.clear();
        // Example crops for demonstration
        marketPrices.add(new MarketPrice("Tomato", 30, 29.5));
        marketPrices.add(new MarketPrice("Paddy", 22, 22));
        marketPrices.add(new MarketPrice("Onion", 18, 20));
        // --- End mock data ---

        if (marketPrices.isEmpty()) {
            showNoMarketData();
        } else {
            textNoMarkets.setVisibility(View.GONE);
            for (MarketPrice price : marketPrices) {
                addMarketPriceItem(price);
            }
        }
        updatePriceSummary();
        updateRecentPriceChecks();
    }

    private void showNoMarketData() {
        layoutMarketPrices.removeAllViews();
        textNoMarkets.setVisibility(View.VISIBLE);
    }

    private void addMarketPriceItem(MarketPrice price) {
        TextView priceItem = new TextView(this);
        priceItem.setText(price.getCrop() + " - ₹" + price.getTodayPrice() + "/kg");
        priceItem.setTextSize(16);
        priceItem.setTextColor(getResources().getColor(R.color.black));
        layoutMarketPrices.addView(priceItem);

        double diff = price.getTodayPrice() - price.getPrevPrice();
        if (diff > 0) numIncreases++;
        if (diff < 0) numDecreases++;

        // Add crop to recent checks if not already present
        if (!recentPriceChecks.contains(price.getCrop())) {
            recentPriceChecks.add(price.getCrop());
        }
    }

    private void updatePriceSummary() {
        textPriceIncreased.setText("↑ " + numIncreases + " Price Increases");
        textPriceDecreased.setText("↓ " + numDecreases + " Price Decreases");
    }

    private void updateRecentPriceChecks() {
        layoutRecentPriceChecks.removeAllViews();
        if (recentPriceChecks.isEmpty()) {
            textNoRecentChecks.setVisibility(View.VISIBLE);
        } else {
            textNoRecentChecks.setVisibility(View.GONE);
            for (String crop : recentPriceChecks) {
                TextView checkItem = new TextView(this);
                checkItem.setText(crop);
                layoutRecentPriceChecks.addView(checkItem);
            }
        }
    }

    // Helper class for holding market price data
    private static class MarketPrice {
        private final String crop;
        private final double todayPrice;
        private final double prevPrice;

        public MarketPrice(String crop, double todayPrice, double prevPrice) {
            this.crop = crop;
            this.todayPrice = todayPrice;
            this.prevPrice = prevPrice;
        }

        public String getCrop() { return crop; }
        public double getTodayPrice() { return todayPrice; }
        public double getPrevPrice() { return prevPrice; }
    }
}
