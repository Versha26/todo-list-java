import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class TaskManager {
    private static final String FILE_NAME = "tasks.dat";
    private List<Task> tasks;
    private int nextId;

    public TaskManager() {
        tasks = loadTasks();
        nextId = tasks.stream().mapToInt(Task::getId).max().orElse(0) + 1;
    }

    public Task addTask(String title, String description) {
        Task task = new Task(nextId++, title, description);
        tasks.add(task);
        saveTasks();
        return task;
    }

    public List<Task> getAllTasks() {
        return tasks;
    }

    public boolean updateTask(int id, String newTitle, String newDescription) {
        for (Task task : tasks) {
            if (task.getId() == id) {
                if (newTitle != null && !newTitle.isBlank()) {
                    task.setTitle(newTitle);
                }
                if (newDescription != null && !newDescription.isBlank()) {
                    task.setDescription(newDescription);
                }
                saveTasks();
                return true;
            }
        }
        return false;
    }

    public boolean markCompleted(int id) {
        for (Task task : tasks) {
            if (task.getId() == id) {
                task.setCompleted(true);
                saveTasks();
                return true;
            }
        }
        return false;
    }

    public boolean deleteTask(int id) {
        boolean removed = tasks.removeIf(task -> task.getId() == id);
        if (removed) {
            saveTasks();
        }
        return removed;
    }

    @SuppressWarnings("unchecked")
    private List<Task> loadTasks() {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            return new ArrayList<>();
        }
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            return (List<Task>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Could not load existing tasks. Starting fresh.");
            return new ArrayList<>();
        }
    }

    private void saveTasks() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(tasks);
        } catch (IOException e) {
            System.out.println("Error saving tasks: " + e.getMessage());
        }
    }
}
