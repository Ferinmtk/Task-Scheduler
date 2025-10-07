package scheduler;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Task {
    private String name;
    private LocalDateTime dueDate;
    private String priority;

    public Task(String name, LocalDateTime dueDate, String priority) {
        this.name = name;
        this.dueDate = dueDate;
        this.priority = priority;
    }

    public String getName() { return name; }
    public LocalDateTime getDueDate() { return dueDate; }
    public String getPriority() { return priority; }

    public String toString() {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        return name + " | " + dueDate.format(fmt) + " | Priority: " + priority;
    }
}
