import java.util.Scanner;

/**
 * IshMain handles user input, validation, and displays
 * weekly comic issue reading statistics using the IshData class.
 */
public class App {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        int[] weekData = new int[7];

        System.out.println("Weekly Comic Issue Tracker");
        
        // Prompt user for 7 days of data
        for (int i = 0; i < weekData.length; i++) {
            System.out.print("Enter issues read for day " + (i + 1) + ": ");

            // Input validation loop
            while (!input.hasNextInt()) {
                System.out.print("Invalid input. Enter a whole number: ");
                input.next(); // clear invalid 
            }

            int value = input.nextInt();

            while (value < 0) {
                System.out.print("No negative numbers allowed. Try again: ");
                while (!input.hasNextInt()) {
                    System.out.print("Invalid input. Enter a whole number: ");
                    input.next();
                }
                value = input.nextInt();
            }

            weekData[i] = value;
        }

        // Create IshData object
        App tracker = new App(weekData);

        // Display results
        System.out.println("Weekly Reading Summary");
        
        System.out.println(tracker.toString());
        System.out.printf("Total Issues: %d%n", tracker.getTotal());
        System.out.printf("Average per Day: %.2f%n", tracker.getAverage());
        System.out.printf("Highest Day: %d%n", tracker.getHighest());
        System.out.printf("Lowest Day: %d%n", tracker.getLowest());

        // Insight message
        System.out.println("/Insight:");
        if (tracker.getTotal() == 0) {
            System.out.println("Looks like a quiet reading week. Maybe next week will be busier!");
        } else if (tracker.getHighest() >= 10) {
            System.out.println("You had at least one huge reading day, fantastic!");
        } else if (tracker.getAverage() >= 5) {
            System.out.println("Solid consistency! You're keeping a strong reading pace.");
        } else {
            System.out.println("A steady week. Keep enjoying your comics at your own pace!");
        }

        input.close();
    }
}
