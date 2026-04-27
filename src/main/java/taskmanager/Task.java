package taskmanager;
import org.checkerframework.checker.nullness.qual.Nullable;

public class Task {
    private String title;
    private @Nullable String description;
    private boolean completed;

    public Task(String title, @Nullable String description) {
        this.title = title;
        this.description = description;
        this.completed = false;
    }

    public String getTitle() {
        return title;
    }

    public @Nullable String getDescription() {
        return description;
    }

    public void markComplete() {
        completed = true;
    }

    public boolean isCompleted() {
        return completed;
    }
}