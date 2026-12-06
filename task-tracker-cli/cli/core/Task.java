package cli.core;
import java.time.Instant;
import java.util.Map;

public class Task {
    private int id;
    private String description;
    private TaskStatus status;
    private Instant createdAt; 
    private Instant updatedAt;

    private final Map<String, TaskStatus> statusMap = Map.of(
        "to-do", TaskStatus.TO_DO,
        "in-progress", TaskStatus.IN_PROGRESS,
        "done", TaskStatus.DONE
    );

    public Task(int id, String description, String status) {
        this.id = id;
        this.description = description;
        this.status = statusMap.get(status);
        
        var now = Instant.now();
        this.createdAt = now;
        this.updatedAt = now;
    }
}
