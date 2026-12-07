package cli.core;
import java.time.Instant;

public class Task {
    public final int id;
    public final Instant createdAt;

    private String description;
    private TaskStatus status;
    private Instant updatedAt;

    public Task(int id, String description, TaskStatus status) {
        this.id = id;
        this.description = description;
        this.status = status;
        
        var now = Instant.now();
        this.createdAt = now;
        this.updatedAt = now;
    }

    public String description() {
        return this.description;
    }

    public TaskStatus status() {
        return this.status;
    }

    public Instant updatedAt() {
        return this.updatedAt;
    }
}
