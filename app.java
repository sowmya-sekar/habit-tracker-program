import habit.habitTracker;
import java.util.Scanner;

public class app {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        habitTracker habits[] = {
            new habitTracker(false, "Exercise"),
            new habitTracker(false, "Attend Meeting")
        };

        while (true) {
            System.out.println("\nWELCOME TO HABIT TRACKER APP");
            System.out.println("Available options:");
            System.out.println("1. View all habits");
            System.out.println("2. Mark habit as completed");
            System.out.println("3. View completed habits");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("\nAll habits:");
                    for (int i = 0; i < habits.length; i++) {
                        System.out.println((i + 1) + ". " + habits[i].getName());
                    }
                    System.out.println("----------------------------");
                    break;

                case 2:
                    System.out.println("\nEnter habit number to mark as completed:");
                    int index = sc.nextInt() - 1;

                    if (index >= 0 && index < habits.length) {
                        habits[index].completed();
                        System.out.println("Habit marked as completed!");
                    } else {
                        System.out.println("Invalid habit number!");
                    }
                    System.out.println("----------------------------");
                    break;

                case 3:
                    System.out.println("\nCompleted habits:");
                    boolean found = false;

                    for (habitTracker habit : habits) {
                        if (habit.getValue()) {
                            System.out.println("- " + habit.getName());
                            found = true;
                        }
                    }

                    if (!found) {
                        System.out.println("No habits completed yet.");
                    }
                    System.out.println("----------------------------");
                    break;

                case 4:
                    System.out.println("Exiting...");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid option! Try again.");
            }
        }
    }
}
