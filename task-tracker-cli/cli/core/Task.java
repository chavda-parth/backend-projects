package cli.core;
import java.time.Instant;

public class Task {
    private int id;
    private String description;
    private TaskStatus status;
    private Instant createdAt; 
    private Instant updatedAt;

    public Task(int id, String description, TaskStatus status) {
        this.id = id;
        this.description = description;
        this.status = status;
        
        var now = Instant.now();
        this.createdAt = now;
        this.updatedAt = now;
    }

    public int getId() {
        return this.id;
    }

    public String getDescription() {
        return this.description;
    }

    public TaskStatus getStatus() {
        return this.status;
    }

    public Instant getCreatedAt() {
        return this.createdAt;
    }

    public Instant getUpdatedAt() {
        return this.updatedAt;
    }
}
