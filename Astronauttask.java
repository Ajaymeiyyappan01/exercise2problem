class Task {
    private String name;
    Task(String name) { this.name = name; }
    public String toString() { return name; }
}

class TaskManager {
    private static TaskManager instance;
    private java.util.ArrayList<Task> tasks;
    private TaskManager() {
        tasks = new java.util.ArrayList<>();
        System.out.println("TaskManager ready.");
    }
    public static TaskManager getInstance() {
        if (instance == null) instance = new TaskManager();
        return instance;
    }
    public void addTask(String name) {
        Task task = new Task(name); // Factory
        tasks.add(task);
        System.out.println("Added: " + task);
    }
    public void removeTask(String name) {
        tasks.removeIf(t -> t.toString().equals(name));
        System.out.println("Removed: " + name);
    }
    public void showTasks() {
        System.out.println("Tasks: " + tasks);
    }
}

public class AstronautSchedule {
    public static void main(String[] args) {
        TaskManager tm = TaskManager.getInstance(); // Singleton
        tm.addTask("Eat");
        tm.addTask("Sleep");
        tm.showTasks();
        tm.removeTask("Eat");
        tm.showTasks();
    }
}