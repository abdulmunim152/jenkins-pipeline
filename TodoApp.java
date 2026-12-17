import java.util.ArrayList;
import java.util.Scanner;

class Task {
    private String description;
    private boolean isCompleted;

    public Task(String description) {
        this.description = description;
        this.isCompleted = false;
    }

    public void markCompleted() {
        this.isCompleted = true;
    }

    @Override
    public String toString() {
        return (isCompleted ? "[X] " : "[ ] ") + description;
    }
}

public class TodoApp {
    public static void main(String[] args) {
        ArrayList<Task> tasks = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        System.out.println("=== Simple Java To-Do Manager ===");

        while (running) {
            System.out.println("\n1. Add Task");
            System.out.println("2. View Tasks");
            System.out.println("3. Complete Task");
            System.out.println("4. Delete Task");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");

            if (!scanner.hasNext()) {
                System.out.println("\nNo input available. Exiting.");
                break;
            }

            if (!scanner.hasNextInt()) {
                System.out.println("Please enter a valid number.");
                scanner.next(); // Clear invalid input
                continue;
            }

            int choice = scanner.nextInt();
            if (scanner.hasNextLine()) {
                scanner.nextLine(); // Consume newline
            }

            switch (choice) {
                case 1:
                    System.out.print("Enter task description: ");
                    if (!scanner.hasNextLine()) {
                        running = false;
                        break;
                    }
                    String desc = scanner.nextLine();
                    tasks.add(new Task(desc));
                    System.out.println("Task added!");
                    break;

                case 2:
                    if (tasks.isEmpty()) {
                        System.out.println("No tasks found.");
                    } else {
                        System.out.println("\n--- Your Tasks ---");
                        for (int i = 0; i < tasks.size(); i++) {
                            System.out.println((i + 1) + ". " + tasks.get(i));
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter task number to mark complete: ");
                    if (scanner.hasNextInt()) {
                        int completeIdx = scanner.nextInt() - 1;
                        if (completeIdx >= 0 && completeIdx < tasks.size()) {
                            tasks.get(completeIdx).markCompleted();
                            System.out.println("Task marked as complete!");
                        } else {
                            System.out.println("Invalid task number.");
                        }
                    }
                    if (scanner.hasNextLine()) {
                        scanner.nextLine();
                    }
                    break;

                case 4:
                    System.out.print("Enter task number to delete: ");
                    if (scanner.hasNextInt()) {
                        int deleteIdx = scanner.nextInt() - 1;
                        if (deleteIdx >= 0 && deleteIdx < tasks.size()) {
                            tasks.remove(deleteIdx);
                            System.out.println("Task deleted!");
                        } else {
                            System.out.println("Invalid task number.");
                        }
                    }
                    if (scanner.hasNextLine()) {
                        scanner.nextLine();
                    }
                    break;

                case 5:
                    running = false;
                    System.out.println("Exiting. Have a productive day!");
                    break;

                default:
                    System.out.println("Invalid choice. Please select 1-5.");
            }
        }
        scanner.close();
    }
}
