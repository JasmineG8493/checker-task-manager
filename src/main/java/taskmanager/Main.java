package taskmanager;

public class Main {
    public static void main(String[] args) {
        User user = new User("Jasmine");
        TaskManager manager = new TaskManager();
        TaskRepository repository = new TaskRepository();

        Task task1 = new Task("Homework", "Finish Checker Framework assignment");
        Task task2 = new Task("Meeting", null);

        manager.addTask(task1);
        manager.addTask(task2);

        Task found = manager.findTask("Meeting");

        System.out.println("User: " + user.getName());

        if (found != null) {
            System.out.println("Found task: " + found.getTitle());
            System.out.println("Description: " + found.getDescription());
            repository.save(found);
        } else {
            System.out.println("Task not found.");
        }
    }
}