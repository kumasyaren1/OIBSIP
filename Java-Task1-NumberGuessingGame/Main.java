import java.util.Scanner;
import java.util.Random;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        System.out.println("Welcome Number Guessing Game!");
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();
        boolean playAgain = true;
        int round = 0;
        ArrayList<String> summaries = new ArrayList<>();
        int maxNumber = 100;
        int maxAttempts = 7;
        System.out.println("Select difficulty: 1) Easy  2) Medium  3) Hard");
        System.out.print("Your choice : ");
        String choiceInput = sc.next();
        int choice = 0;
        try {
            choice = Integer.parseInt(choiceInput);
        } catch (NumberFormatException e) {
            // invalid input: choice stays 0, default selects Medium
        }
        switch (choice) {
            case 1:
                maxNumber = 50;
                maxAttempts = 10;
                break;
            case 2:
                maxNumber = 100;
                maxAttempts = 7;
                break;
            case 3:
                maxNumber = 200;
                maxAttempts = 5;
                break;
            default:
                System.out.println("Invalid choice, Medium selected.");
        }
        while (playAgain) {
            round++;
            int secret = rand.nextInt(maxNumber) + 1;
            int attempts = 0;
            boolean won = false;
            while (attempts < maxAttempts) {
                System.out.print("Enter a number : ");
                String input = sc.next();
                int number;
                try {
                    number = Integer.parseInt(input);
                } catch (NumberFormatException e) {
                    System.out.println("Please enter a valid number!");
                    continue;
                }
                if (number < 1 || number > maxNumber) {
                    System.out.println("Please enter a number between 1 and " + maxNumber + "!");
                    continue;
                }
                attempts++;
                if (number < secret) {
                    System.out.println("Too Low!");
                } else if (number > secret) {
                    System.out.println("Too High!");
                } else {
                    System.out.println("Correct! You found it in " + attempts + " attempts.");
                    won = true;
                    summaries.add("Round " + round + " - guessed in " + attempts + " attempts");
                    break;
                }
            }

            if (!won) {
                System.out.println("You Lost! The number was " + secret);
                summaries.add("Round " + round + " - lost, number was " + secret);
            }

            System.out.println("Play Again ? (yes/no) ");
            String answer = sc.next();
            if (answer.equalsIgnoreCase("yes")) {
                playAgain = true;
            } else {
                playAgain = false;
            }
        }
        for (String s : summaries) {
            System.out.println(s);
        }
    }
}