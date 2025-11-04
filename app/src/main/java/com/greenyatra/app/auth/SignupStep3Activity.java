package com.greenyatra.app.auth;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.*;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.greenyatra.app.R;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;

public class SignupStep3Activity extends AppCompatActivity {

    private LinearLayout layoutCropContainer;
    private Button buttonAddCrop, buttonBack, buttonFinish;
    private LayoutInflater inflater;

    private static final int MAX_CROPS = 5;
    // Example crop list; replace with your full list or load from resources
    private final String[] DEFAULT_CROPS = new String[] {
            "Wheat", "Rice", "Maize", "Sugarcane", "Cotton",
            "Potato", "Tomato", "Onion", "Banana", "Others"
    };

    // keep references to the inflated crop views (so we can iterate and validate)
    private final List<View> cropViews = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_signup_step3);

        inflater = LayoutInflater.from(this);
        layoutCropContainer = findViewById(R.id.layoutCropContainer);
        buttonAddCrop = findViewById(R.id.buttonAddCrop);
        buttonBack = findViewById(R.id.buttonBack);
        buttonFinish = findViewById(R.id.buttonFinishCreate);

        // initially add one crop block
        addCropBlock();

        buttonAddCrop.setOnClickListener(v -> {
            if (cropViews.size() >= MAX_CROPS) {
                Toast.makeText(this, "Max " + MAX_CROPS + " crops allowed", Toast.LENGTH_SHORT).show();
                return;
            }
            addCropBlock();
        });

        buttonBack.setOnClickListener(v -> finish());

        buttonFinish.setOnClickListener(v -> {
            if (!validateAllCrops()) return;

            // collect crop data and return or save
            ArrayList<String> cropSummary = new ArrayList<>();
            for (View cropView : cropViews) {
                String name = getCropNameFromView(cropView);
                String area = ((EditText) cropView.findViewById(R.id.editTextCropArea)).getText().toString().trim();
                String location = ((EditText) cropView.findViewById(R.id.editTextFieldLocation)).getText().toString().trim();
                String months = ((EditText) cropView.findViewById(R.id.editTextHarvestMonths)).getText().toString().trim();
                String start = ((TextView) cropView.findViewById(R.id.textStartMonth)).getText().toString().trim();
                String end = ((TextView) cropView.findViewById(R.id.textEndMonth)).getText().toString().trim();

                // simple summary string; you can change to JSON or model object
                cropSummary.add(name + "|" + area + "|" + location + "|" + months + "|" + start + "|" + end);
            }

            // Return to previous activity with results (or save to DB / send to server here)
            Intent result = new Intent();
            result.putStringArrayListExtra("crops", cropSummary);
            setResult(RESULT_OK, result);
            finish();
        });
    }

    // Inflate a crop_item and wire logic
    private void addCropBlock() {
        final View cropView = inflater.inflate(R.layout.crop_item, layoutCropContainer, false);

        // spinner setup
        Spinner spinner = cropView.findViewById(R.id.spinnerCropName);
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, DEFAULT_CROPS);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(adapter);

        EditText editOther = cropView.findViewById(R.id.editTextCropNameOther);
        EditText editArea = cropView.findViewById(R.id.editTextCropArea);
        EditText editLocation = cropView.findViewById(R.id.editTextFieldLocation);
        EditText editMonths = cropView.findViewById(R.id.editTextHarvestMonths);
        TextView tvStart = cropView.findViewById(R.id.textStartMonth);
        TextView tvEnd = cropView.findViewById(R.id.textEndMonth);
        Button btnRemove = cropView.findViewById(R.id.btnRemoveCrop);

        // spinner selection: show/hide 'other' field
        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                String sel = (String) parent.getItemAtPosition(position);
                if ("Others".equalsIgnoreCase(sel) || "Other".equalsIgnoreCase(sel)) {
                    editOther.setVisibility(View.VISIBLE);
                } else {
                    editOther.setVisibility(View.GONE);
                    editOther.setText("");
                }
            }
            @Override public void onNothingSelected(AdapterView<?> parent) {}
        });

        // start month click: open a DatePicker (we use only month/year)
        tvStart.setOnClickListener(v -> {
            final Calendar c = Calendar.getInstance();
            int y = c.get(Calendar.YEAR);
            int m = c.get(Calendar.MONTH);

            DatePickerDialog dp = new DatePickerDialog(SignupStep3Activity.this, (view, year, monthOfYear, dayOfMonth) -> {
                // monthOfYear is 0-based
                String startText = String.format(Locale.getDefault(), "%02d/%d", monthOfYear + 1, year);
                tvStart.setText(startText);
                // after start set, update end using harvest months (if present)
                updateEndMonth(tvStart, editMonths, tvEnd);
            }, y, m, c.get(Calendar.DAY_OF_MONTH));

            // hide day spinner visually (if available on device) is not standardized;
            // we still show DatePicker, user will choose day but we only use month/year
            dp.show();
        });

        // when harvest months changes, update end month
        editMonths.setOnFocusChangeListener((v, hasFocus) -> {
            if (!hasFocus) updateEndMonth(tvStart, editMonths, tvEnd);
        });

        editMonths.addTextChangedListener(new SimpleTextWatcher() {
            @Override public void afterTextChanged(android.text.Editable s) {
                updateEndMonth(tvStart, editMonths, tvEnd);
            }
        });

        // remove button
        btnRemove.setOnClickListener(v -> {
            layoutCropContainer.removeView(cropView);
            cropViews.remove(cropView);
            // enable add button if below limit
            if (cropViews.size() < MAX_CROPS) buttonAddCrop.setEnabled(true);
        });

        // add to container & list
        layoutCropContainer.addView(cropView);
        cropViews.add(cropView);

        // disable add button if reach limit
        if (cropViews.size() >= MAX_CROPS) {
            buttonAddCrop.setEnabled(false);
            Toast.makeText(this, "Maximum " + MAX_CROPS + " crops reached", Toast.LENGTH_SHORT).show();
        }
    }

    private static void updateEndMonth(@NonNull TextView startTv, @NonNull EditText monthsEd, @NonNull TextView endTv) {
        String start = startTv.getText().toString();
        String monthsStr = monthsEd.getText().toString().trim();
        if (TextUtils.isEmpty(start) || TextUtils.isEmpty(monthsStr)) {
            endTv.setText("End: -");
            return;
        }

        // parse start like MM/YYYY
        try {
            String[] parts = start.split("/");
            if (parts.length < 2) {
                endTv.setText("End: -");
                return;
            }
            int startMonth = Integer.parseInt(parts[0]); // 1..12
            int startYear = Integer.parseInt(parts[1]);
            int months = Integer.parseInt(monthsStr);
            if (months <= 0) {
                endTv.setText("End: -");
                return;
            }

            // compute end: add months-1 to start month (so duration months includes start)
            int totalMonths = (startYear * 12 + (startMonth - 1)) + (months - 1);
            int endYear = totalMonths / 12;
            int endMonth = (totalMonths % 12) + 1;
            String endText = String.format(Locale.getDefault(), "End: %02d/%d", endMonth, endYear);
            endTv.setText(endText);
        } catch (Exception ex) {
            endTv.setText("End: -");
        }
    }

    // returns true if every crop block validates
    private boolean validateAllCrops() {
        if (cropViews.isEmpty()) {
            Toast.makeText(this, "Add at least one crop", Toast.LENGTH_SHORT).show();
            return false;
        }

        int idx = 1;
        for (View cv : cropViews) {
            String name = getCropNameFromView(cv);
            EditText areaEd = cv.findViewById(R.id.editTextCropArea);
            EditText locEd = cv.findViewById(R.id.editTextFieldLocation);
            EditText monthsEd = cv.findViewById(R.id.editTextHarvestMonths);
            TextView startTv = cv.findViewById(R.id.textStartMonth);

            if (TextUtils.isEmpty(name)) {
                Toast.makeText(this, "Crop #" + idx + ": choose a name", Toast.LENGTH_SHORT).show();
                return false;
            }
            if (TextUtils.isEmpty(areaEd.getText().toString().trim())) {
                areaEd.setError("Required");
                areaEd.requestFocus();
                return false;
            }
            if (TextUtils.isEmpty(locEd.getText().toString().trim())) {
                locEd.setError("Required");
                locEd.requestFocus();
                return false;
            }
            String months = monthsEd.getText().toString().trim();
            if (TextUtils.isEmpty(months)) {
                monthsEd.setError("Required");
                monthsEd.requestFocus();
                return false;
            }
            // start month should be set
            if (startTv.getText().toString().equals("Start Month") || startTv.getText().toString().trim().isEmpty()) {
                Toast.makeText(this, "Crop #" + idx + ": pick Start Month", Toast.LENGTH_SHORT).show();
                return false;
            }
            idx++;
        }
        return true;
    }

    private String getCropNameFromView(@NonNull View cropView) {
        Spinner spinner = cropView.findViewById(R.id.spinnerCropName);
        EditText other = cropView.findViewById(R.id.editTextCropNameOther);
        String sel = (String) spinner.getSelectedItem();
        if ("Others".equalsIgnoreCase(sel) || "Other".equalsIgnoreCase(sel)) {
            return other.getText().toString().trim();
        } else {
            return sel != null ? sel : "";
        }
    }

    // small helper text watcher (to avoid verbosity)
    private abstract static class SimpleTextWatcher implements android.text.TextWatcher {
        @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
        @Override public void onTextChanged(CharSequence s, int start, int before, int count) {}
    }
}
