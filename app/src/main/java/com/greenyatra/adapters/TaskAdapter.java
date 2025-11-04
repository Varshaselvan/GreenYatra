package com.greenyatra.adapters;
import android.view.*;
import android.widget.*;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.greenyatra.model.Task;
import com.greenyatra.app.R;
import java.util.List;

public class TaskAdapter extends RecyclerView.Adapter<TaskAdapter.TaskViewHolder> {

    public interface StatusChangeListener {
        void onStatusChanged(Task task, boolean isDone);
    }

    private List<Task> tasks;
    private StatusChangeListener listener;

    public TaskAdapter(List<Task> tasks, StatusChangeListener listener) {
        this.tasks = tasks;
        this.listener = listener;
    }

    public void updateTasks(List<Task> newTasks) {
        tasks.clear();
        tasks.addAll(newTasks);
        notifyDataSetChanged();
    }

    @Override
    public int getItemCount() { return tasks.size(); }

    @NonNull
    @Override
    public TaskViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_task, parent, false);
        return new TaskViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull TaskViewHolder holder, int position) {
        Task task = tasks.get(position);

        holder.textTaskName.setText(task.getTitle()); // Title
        holder.textDueDate.setText("Due: " + task.getDueDate());
        holder.textPriorityChip.setText(task.getPriority());
        holder.textStatusChip.setText(task.getStatus());
        holder.checkBox.setChecked("Completed".equalsIgnoreCase(task.getStatus()));

        // Priority indicator color
        int colorRes;
        switch (task.getPriority().toLowerCase()) {
            case "urgent": colorRes = R.color.task_priority_urgent; break;
            case "high": colorRes = R.color.task_priority_high; break;
            case "medium": colorRes = R.color.task_priority_medium; break;
            case "low":
            default: colorRes = R.color.task_priority_low; break;
        }
        holder.priorityIndicator.setBackgroundResource(colorRes);

        holder.checkBox.setOnCheckedChangeListener(null);
        holder.checkBox.setOnCheckedChangeListener((cb, checked) -> {
            if (listener != null) listener.onStatusChanged(task, checked);
        });
    }

    static class TaskViewHolder extends RecyclerView.ViewHolder {
        View priorityIndicator;
        CheckBox checkBox;
        TextView textTaskName, textDueDate, textPriorityChip, textStatusChip;
        TaskViewHolder(View v) {
            super(v);
            priorityIndicator = v.findViewById(R.id.priorityIndicator);
            checkBox = v.findViewById(R.id.checkBoxTask);
            textTaskName = v.findViewById(R.id.textTaskName);
            textDueDate = v.findViewById(R.id.textDueDate);
            textPriorityChip = v.findViewById(R.id.textPriorityChip);
            textStatusChip = v.findViewById(R.id.textStatusChip);
        }
    }
}
