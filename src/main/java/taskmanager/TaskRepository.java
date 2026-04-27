package taskmanager;

public class TaskRepository {
    public void save(Task task) {
        System.out.println("Saving task: " + task.getTitle());
    }
}