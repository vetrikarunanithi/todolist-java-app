import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        TaskManager manager = new TaskManager();
        manager.loadTasks();

        while (true) {
            System.out.println("\n=== TO-DO LIST MENU ===");
            System.out.println("1. Add Task");
            System.out.println("2. View Tasks");
            System.out.println("3. Mark Task as Completed");
            System.out.println("4. Delete Task");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");
            int choice = sc.nextInt();
            sc.nextLine(); // clear buffer

            switch (choice) {
                case 1 -> {
                    System.out.print("Enter task description: ");
                    manager.addTask(sc.nextLine());
                }
                case 2 -> manager.showTasks();
                case 3 -> {
                    System.out.print("Enter task number to mark: ");
                    manager.markTask(sc.nextInt() - 1);
                }
                case 4 -> {
                    System.out.print("Enter task number to delete: ");
                    manager.deleteTask(sc.nextInt() - 1);
                }
                case 5 -> {
                    System.out.println("Goodbye!");
                    return;
                }
                default -> System.out.println("Invalid choice.");
            }
        }
    }
}
