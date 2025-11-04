package com.greenyatra.data;

import com.greenyatra.model.Task;
import java.util.ArrayList;
import java.util.List;

public class FakeData {
    public static List<Task> getTasks() {
        List<Task> tasks = new ArrayList<>();
        tasks.add(new Task("Fertilizer spraying", "Do at Section B", "Fertilizing", "Section B", "Urgent", "Paddy", "05/08/2025", "Pending"));
        tasks.add(new Task("Weeding", "Remove weeds", "Harvesting", "Field 1", "Medium", "Wheat", "05/08/2025", "Completed"));
        // Add more if needed
        return tasks;
    }
}
