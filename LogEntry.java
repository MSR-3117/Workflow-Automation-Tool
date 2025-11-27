import java.time.LocalDateTime;

public class LogEntry {
    private String message;
    private LocalDateTime timestamp;

    public LogEntry(String message) {
        this.message = message;
        this.timestamp = LocalDateTime.now();
    }

    @Override
    public String toString() {
        return timestamp + " - " + message;
    }
}