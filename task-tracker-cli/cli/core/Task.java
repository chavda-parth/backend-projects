package cli.core;
import java.time.Instant;
import java.util.Objects;

public class Task {
    public final int id;
    public final Instant createdAt;

    private String description;
    private TaskStatus status;
    private Instant updatedAt;

    public Task(int id, String description, TaskStatus status) {
        if (id < 0) {
            throw new IllegalArgumentException("id must not be negative");
        }


        if (description == null) {
            throw new NullPointerException("description must not be null");
        }
        
        if (description.isEmpty()) {
            throw new IllegalArgumentException("description must not be empty");
        }

        this.id = id;
        this.description = description;
        this.status = Objects.requireNonNull(status, "status must not be null");
        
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
