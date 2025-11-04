package com.greenyatra.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.*;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.greenyatra.app.R;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;
import java.util.List;

public class TaskActivity extends AppCompatActivity {

    private TextView todayTotal, pendingTotal, completedTotal;
    private Spinner spinnerStatus, spinnerPriority;
    private RecyclerView recyclerTasks;
    private LinearLayout layoutNoTasks;
    private LinearLayout layoutWeeksProgress;
    private FloatingActionButton fabAddTask;

    private TaskAdapter taskAdapter;
    private List<Task> taskList = new ArrayList<>();

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_task);

        todayTotal = findViewById(R.id.todayTotal);
        pendingTotal = findViewById(R.id.pendingTotal);
        completedTotal = findViewById(R.id.completedTotal);

        spinnerStatus = findViewById(R.id.spinnerStatus);
        spinnerPriority = findViewById(R.id.spinnerPriority);

        recyclerTasks = findViewById(R.id.recyclerTasks);
        layoutNoTasks = findViewById(R.id.layoutNoTasks);
        layoutWeeksProgress = findViewById(R.id.layoutWeeksProgress);
        fabAddTask = findViewById(R.id.fabAddTask);

        recyclerTasks.setLayoutManager(new LinearLayoutManager(this));
        taskAdapter = new TaskAdapter(taskList);
        recyclerTasks.setAdapter(taskAdapter);

        loadTasks(); // Fetch tasks (mock or backend)
        updateTaskCounts();
        setupSpinners();
        setupFab();
    }

    private void loadTasks() {
        // TODO: Load from DB or API

        // Mock tasks sample for now
        taskList.clear();
        taskList.add(new Task("Fertilizer spraying at Section B", "Tomorrow", "Urgent", "Pending", false));
        taskList.add(new Task("Pesticide spraying", "Today", "Medium", "Completed", true));
        taskList.add(new Task("Harvesting", "Next week", "Low", "Pending", false));

        taskAdapter.notifyDataSetChanged();
        updateTaskVisibility();
    }

    private void updateTaskCounts() {
        int todayCount = 0, pendingCount = 0, completedCount = 0;
        for (Task task : taskList) {
            if ("Today".equalsIgnoreCase(task.getDueDate())) todayCount++;
            if ("Pending".equalsIgnoreCase(task.getStatus())) pendingCount++;
            if ("Completed".equalsIgnoreCase(task.getStatus())) completedCount++;
        }
        todayTotal.setText(String.valueOf(todayCount));
        pendingTotal.setText(String.valueOf(pendingCount));
        completedTotal.setText(String.valueOf(completedCount));
    }

    private void updateTaskVisibility() {
        if (taskList.isEmpty()) {
            recyclerTasks.setVisibility(View.GONE);
            layoutNoTasks.setVisibility(View.VISIBLE);
        } else {
            recyclerTasks.setVisibility(View.VISIBLE);
            layoutNoTasks.setVisibility(View.GONE);
        }
    }

    private void setupSpinners() {
        // TODO: populate spinner with real status and priority values

        ArrayAdapter<CharSequence> statusAdapter = ArrayAdapter.createFromResource(this,
                R.array.task_status_array, android.R.layout.simple_spinner_item);
        statusAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerStatus.setAdapter(statusAdapter);

        ArrayAdapter<CharSequence> priorityAdapter = ArrayAdapter.createFromResource(this,
                R.array.task_priority_array, android.R.layout.simple_spinner_item);
        priorityAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerPriority.setAdapter(priorityAdapter);

        // Add spinner listeners to filter tasks dynamically (optional)
    }

    private void setupFab() {
        fabAddTask.setOnClickListener(v -> {
            Intent intent = new Intent(TaskActivity.this, AddTaskActivity.class);
            startActivity(intent);
        });
    }
}
