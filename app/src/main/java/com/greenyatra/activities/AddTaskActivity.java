package com.greenyatra.activities;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import com.greenyatra.app.R;
import java.util.Calendar;

public class AddTaskActivity extends AppCompatActivity {

    private EditText editTextTaskTitle, editTextTaskDescription, editTextLocation, editTextCropType;
    private Spinner spinnerCategory, spinnerPriority;
    private TextView textDueDate;
    private Button buttonCreate, buttonCancel;

    private Calendar dueDateCalendar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_task);

        editTextTaskTitle = findViewById(R.id.editTextTaskTitle);
        editTextTaskDescription = findViewById(R.id.editTextTaskDescription);
        editTextLocation = findViewById(R.id.editTextLocation);
        editTextCropType = findViewById(R.id.editTextCropType);
        spinnerCategory = findViewById(R.id.spinnerCategory);
        spinnerPriority = findViewById(R.id.spinnerPriority);
        textDueDate = findViewById(R.id.textDueDate);
        buttonCreate = findViewById(R.id.buttonCreate);
        buttonCancel = findViewById(R.id.buttonCancel);

        dueDateCalendar = Calendar.getInstance();

        setupSpinners();
        setupListeners();
    }

    private void setupSpinners() {
        ArrayAdapter<CharSequence> categoryAdapter = ArrayAdapter.createFromResource(this,
                R.array.task_category_array, android.R.layout.simple_spinner_item);
        categoryAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerCategory.setAdapter(categoryAdapter);

        ArrayAdapter<CharSequence> priorityAdapter = ArrayAdapter.createFromResource(this,
                R.array.task_priority_array, android.R.layout.simple_spinner_item);
        priorityAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerPriority.setAdapter(priorityAdapter);
    }

    private void setupListeners() {
        textDueDate.setOnClickListener(v -> showDatePickerDialog());

        buttonCreate.setOnClickListener(v -> {
            if (validateInput()) {
                // Retrieve inputs and create new task object
                String title = editTextTaskTitle.getText().toString().trim();
                String description = editTextTaskDescription.getText().toString().trim();
                String category = spinnerCategory.getSelectedItem().toString();
                String location = editTextLocation.getText().toString().trim();
                String priority = spinnerPriority.getSelectedItem().toString();
                String cropType = editTextCropType.getText().toString().trim();
                String dueDate = textDueDate.getText().toString();

                // TODO: Save task to database or send to backend

                // Finish this activity and return to TaskActivity
                finish();
            }
        });

        buttonCancel.setOnClickListener(v -> finish());
    }

    private void showDatePickerDialog() {
        DatePickerDialog datePickerDialog = new DatePickerDialog(this,
                (view, year, month, dayOfMonth) -> {
                    dueDateCalendar.set(year, month, dayOfMonth);
                    updateDueDateLabel();
                },
                dueDateCalendar.get(Calendar.YEAR),
                dueDateCalendar.get(Calendar.MONTH),
                dueDateCalendar.get(Calendar.DAY_OF_MONTH));
        datePickerDialog.show();
    }

    private void updateDueDateLabel() {
        String dateText = String.format("%d-%02d-%02d", dueDateCalendar.get(Calendar.YEAR),
                dueDateCalendar.get(Calendar.MONTH) + 1,
                dueDateCalendar.get(Calendar.DAY_OF_MONTH));
        textDueDate.setText(dateText);
    }

    private boolean validateInput() {
        if (editTextTaskTitle.getText().toString().trim().isEmpty()) {
            editTextTaskTitle.setError("Task Title is required");
            editTextTaskTitle.requestFocus();
            return false;
        }

        if (spinnerCategory.getSelectedItemPosition() == 0) {
            Toast.makeText(this, "Please select a category", Toast.LENGTH_SHORT).show();
            spinnerCategory.requestFocus();
            return false;
        }

        if (textDueDate.getText().toString().equals("Select due date")) {
            Toast.makeText(this, "Please select a due date", Toast.LENGTH_SHORT).show();
            textDueDate.requestFocus();
            return false;
        }
        return true;
    }
}
