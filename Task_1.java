import java.util.Random;
import java.util.Scanner;

public class Task_1 {

    // Method to play a single round
    public static int playRound(int roundNumber, Scanner sc) {
        System.out.println("\n--- Round " + roundNumber + " ---");

        Random rand = new Random();
        int number = rand.nextInt(100) + 1; // Generates number from 1 to 100
        int attempts = 0;
        int maxAttempts = 7; // You can change this value

        while (attempts < maxAttempts) {
            System.out.print("Enter your guess (1 to 100): ");

            // Input validation
            if (!sc.hasNextInt()) {
                System.out.println("Invalid input. Please enter a number.");
                sc.next(); // Clear invalid input
                continue;
            }

            int guess = sc.nextInt();
            attempts++;

            if (guess < number) {
                System.out.println("Too low! Try again.");
            }
            else if (guess > number) {
                System.out.println("Too high! Try again.");
            }
            else {
                System.out.println("Correct! You guessed the number in " + attempts + " attempts.");
                return maxAttempts - attempts + 1; // Score calculation
            }
        }

        System.out.println("\nYou've used all attempts! The correct number was: " + number);
        return 0; // No score if failed
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int totalScore = 0;
        int round = 1;

        System.out.println("WELCOME TO THE NUMBER GUESSING GAME!");
        System.out.println("Try to guess the number between 1 and 100.\n");

        while (true) {
            int roundScore = playRound(round, sc);
            totalScore += roundScore;

            System.out.println("Score for Round " + round + ": " + roundScore);
            System.out.println("Total Score: " + totalScore);

            System.out.print("\nDo you want to play another round? (yes/no): ");
            String choice = sc.next().toLowerCase();

            if (!choice.equals("yes")) {
                break;
            }

            round++;
        }

        System.out.println("\nThanks for playing!");
        System.out.println("Your Final Score: " + totalScore);

        sc.close();
    }
}
