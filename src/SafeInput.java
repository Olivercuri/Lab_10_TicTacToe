import java.util.Scanner;

public class SafeInput {

    // Get an integer within a specified range
    public static int getRangedInt(
            Scanner console,
            String prompt,
            int low,
            int high) {

        int value;

        while (true) {

            System.out.print(prompt);

            if (console.hasNextInt()) {

                value = console.nextInt();
                console.nextLine();

                if (value >= low && value <= high) {
                    return value;
                } else {

                    System.out.println(
                            "Please enter a number between "
                                    + low + " and " + high + "."
                    );
                }

            } else {

                String trash = console.nextLine();

                System.out.println(
                        "Invalid input: " + trash
                );
            }
        }
    }

    // Get a Yes or No confirmation
    public static boolean getYNConfirm(
            Scanner console,
            String prompt) {

        while (true) {

            System.out.print(prompt + " (Y/N): ");

            String input = console.nextLine().trim();

            if (input.equalsIgnoreCase("Y")) {

                return true;

            } else if (input.equalsIgnoreCase("N")) {

                return false;

            } else {

                System.out.println("Please enter Y or N.");
            }
        }
    }
}