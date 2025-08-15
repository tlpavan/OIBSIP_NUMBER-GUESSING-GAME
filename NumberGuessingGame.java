import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();
        
        int lowerBound = 1;
        int upperBound = 100;
        int numberToGuess = rand.nextInt(upperBound - lowerBound + 1) + lowerBound;
        
        int maxAttempts = 10; // You can change this
        int attempts = 0;
        int score = 100; // Starting score

        System.out.println("🎯 Welcome to the Number Guessing Game!");
        System.out.println("I have picked a number between " + lowerBound + " and " + upperBound);
        System.out.println("You have " + maxAttempts + " attempts to guess it.");

        while (attempts < maxAttempts) {
            System.out.print("Enter your guess: ");
            int guess = sc.nextInt();
            attempts++;

            if (guess == numberToGuess) {
                System.out.println("🎉 Congratulations! You guessed the number in " + attempts + " attempts.");
                score -= (attempts - 1) * 10;
                System.out.println("Your Score: " + score);
                break;
            } else if (guess < numberToGuess) {
                System.out.println("📉 Too low! Try again.");
            } else {
                System.out.println("📈 Too high! Try again.");
            }

            if (attempts == maxAttempts) {
                System.out.println("❌ Out of attempts! The number was: " + numberToGuess);
                System.out.println("Your Score: 0");
            }
        }
        sc.close();
    }
}
