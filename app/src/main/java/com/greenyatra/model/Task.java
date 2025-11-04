public class Task {
    private String title;
    private String dueDate;
    private String priority;
    private String status;
    private boolean completed;

    public Task(String title, String dueDate, String priority, String status, boolean completed) {
        this.title = title;
        this.dueDate = dueDate;
        this.priority = priority;
        this.status = status;
        this.completed = completed;
    }

    // Getters and setters here

    public String getTitle() { return title; }
    public String getDueDate() { return dueDate; }
    public String getPriority() { return priority; }
    public String getStatus() { return status; }
    public boolean isCompleted() { return completed; }

    public void setTitle(String title) { this.title = title; }
    public void setDueDate(String dueDate) { this.dueDate = dueDate; }
    public void setPriority(String priority) { this.priority = priority; }
    public void setStatus(String status) { this.status = status; }
    public void setCompleted(boolean completed) { this.completed = completed; }
}
