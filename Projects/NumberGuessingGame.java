package Projects;

import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {

    public static void main(String[] args) {
        // Create instances of Random and Scanner
        Random rand = new Random();
        Scanner scanner = new Scanner(System.in);

        // Generate a random number between 1 and 100
        int randomNumber = rand.nextInt(100) + 1;
        int attempts = 0;
        final int MAX_ATTEMPTS = 10;
        boolean hasGuessedCorrectly = false;

        System.out.println("=====================================");
        System.out.println("    Welcome to the Guessing Game!    ");
        System.out.println("=====================================");
        System.out.println("I have picked a number between 1 and 100.");
        System.out.println("You have " + MAX_ATTEMPTS + " attempts to guess it.");
        System.out.println();

        // Loop for the number of attempts
        while (attempts < MAX_ATTEMPTS && !hasGuessedCorrectly) {
            System.out.print("Enter your guess: ");

            // Check if the input is an integer
            if (scanner.hasNextInt()) {
                int playerGuess = scanner.nextInt();
                attempts++;

                // Compare the player's guess with the random number
                if (playerGuess == randomNumber) {
                    System.out.println("Congratulations! You guessed the number correctly in " + attempts + " attempts!");
                    hasGuessedCorrectly = true;
                } else if (playerGuess > randomNumber) {
                    System.out.println("Too high! Try again.");
                } else {
                    System.out.println("Too low! Try again.");
                }
            } else {
                System.out.println("Invalid input. Please enter a valid number.");
                scanner.next(); // Clear the invalid input
            }
        }

        // Check if the player ran out of attempts
        if (!hasGuessedCorrectly) {
            System.out.println("Sorry, you've run out of attempts. The number was: " + randomNumber);
        }

        // Close the scanner
        scanner.close();
    }
}
