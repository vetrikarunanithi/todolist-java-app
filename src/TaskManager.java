import java.io.*;
import java.util.*;

public class TaskManager {
    private List<Task> tasks = new ArrayList<>();
    private final String FILE_NAME = "tasks.txt";

    public void addTask(String description) {
        tasks.add(new Task(description));
        saveTasks();
    }

    public void showTasks() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks found!");
            return;
        }
        for (int i = 0; i < tasks.size(); i++) {
            System.out.println((i + 1) + ". " + tasks.get(i));
        }
    }

    public void markTask(int index) {
        if (index >= 0 && index < tasks.size()) {
            tasks.get(index).markCompleted();
            saveTasks();
        }
    }

    public void deleteTask(int index) {
        if (index >= 0 && index < tasks.size()) {
            tasks.remove(index);
            saveTasks();
        }
    }

    public void saveTasks() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(FILE_NAME))) {
            for (Task t : tasks) {
                writer.println(t.isCompleted() + ";" + t.getDescription());
            }
        } catch (IOException e) {
            System.out.println("Error saving tasks.");
        }
    }

    public void loadTasks() {
        tasks.clear();
        try (Scanner scanner = new Scanner(new File(FILE_NAME))) {
            while (scanner.hasNextLine()) {
                String[] parts = scanner.nextLine().split(";", 2);
                Task t = new Task(parts[1]);
                if (parts[0].equals("true")) t.markCompleted();
                tasks.add(t);
            }
        } catch (FileNotFoundException e) {
            // ignore if file doesn’t exist yet
        }
    }
}
