import java.util.ArrayList;
import java.util.List;

public class WorkflowManager {

    private List<Task> tasks = new ArrayList<>();

    public void createTask(Task task) {
        tasks.add(task);
        System.out.println("Task created successfully.");
    }

    public void updateStatus(int id, String newStatus) {
        Task t = findTask(id);
        if (t != null) {
            t.setStatus(newStatus);
            System.out.println("Status updated.");
        } else {
            System.out.println("Task not found.");
        }
    }

    public void reassignTask(int id, String newAssignee) {
        Task t = findTask(id);
        if (t != null) {
            t.setAssignee(newAssignee);
            System.out.println("Task reassigned.");
        } else {
            System.out.println("Task not found.");
        }
    }

    public void viewTasks() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks available.");
        } else {
            for (Task t : tasks) {
                System.out.println(t);
            }
        }
    }

    public void viewLogs(int id) {
        Task t = findTask(id);
        if (t != null) {
            System.out.println("Activity Log:");
            for (LogEntry log : t.getLogs()) {
                System.out.println(log);
            }
        } else {
            System.out.println("Task not found.");
        }
    }

    private Task findTask(int id) {
        for (Task t : tasks) {
            if (t.getId() == id) return t;
        }
        return null;
    }
}