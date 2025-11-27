import java.util.ArrayList;
import java.util.List;

public class Task {
    private int id;
    private String title;
    private String description;
    private String assignee;
    private String status;
    private String priority;
    private List<LogEntry> logs = new ArrayList<>();

    public Task(int id, String title, String description, String assignee, String priority) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.assignee = assignee;
        this.priority = priority;
        this.status = "Open";
        logs.add(new LogEntry("Task created"));
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getAssignee() {
        return assignee;
    }

    public String getDescription() {
        return description;
    }

    public String getPriority() {
        return priority;
    }

    public String getStatus() {
        return status;
    }

    public List<LogEntry> getLogs() {
        return logs;
    }

    public void setStatus(String status) {
        this.status = status;
        logs.add(new LogEntry("Status updated to: " + status));
    }

    public void setAssignee(String assignee) {
        this.assignee = assignee;
        logs.add(new LogEntry("Reassigned to: " + assignee));
    }

    @Override
    public String toString() {
        return "ID: " + id +
                " | Title: " + title +
                " | Status: " + status +
                " | Priority: " + priority +
                " | Assignee: " + assignee;
    }
}