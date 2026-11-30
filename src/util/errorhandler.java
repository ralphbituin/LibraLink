package src.util;

import java.util.Scanner;

/**
 * Simple input helper for LibraLink.
 * Keeps all console input and validation in one place.
 */
public final class errorhandler {

    private errorhandler() {
        // utility class
    }

    /** Reads text and keeps asking until the user types something. */
    public static String readText(Scanner input, String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = input.nextLine().trim();
            if (!value.isEmpty()) {
                return value;
            }
            System.out.println("Input cannot be empty. Please try again.");
        }
    }

    /** Reads a whole number and keeps asking until the input is valid. */
    public static int readInt(Scanner input, String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = input.nextLine().trim();
            try {
                return Integer.parseInt(value);
            } catch (NumberFormatException ex) {
                System.out.println("Please enter a valid whole number.");
            }
        }
    }

    /** Reads a whole number that must be between min and max (inclusive). */
    public static int readInt(Scanner input, String prompt, int min, int max) {
        while (true) {
            int value = readInt(input, prompt);
            if (value >= min && value <= max) {
                return value;
            }
            System.out.println("Please enter a number from " + min + " to " + max + ".");
        }
    }

    /** Prints an error message in a consistent format. */
    public static void error(String message) {
        System.out.println("Error: " + message);
    }

    /** Prints a success message in a consistent format. */
    public static void success(String message) {
        System.out.println(message);
    }
}
