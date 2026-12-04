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
        while (playAgain) {
            round++;
            int secret = rand.nextInt(100) + 1;
            int attempts = 0;
            boolean won = false;
            while (attempts < 7) {
                System.out.print("Enter a number : ");
                String input = sc.next();
                int number;
                try {
                    number = Integer.parseInt(input);
                } catch (NumberFormatException e) {
                    System.out.println("Please enter a valid number!");
                    continue;
                }
                if (number < 1 || number > 100) {
                    System.out.println("Please enter a number between 1 and 100!");
                    continue;
                }
                attempts++;
                if (number < secret){
                    System.out.println("Too Low!");}
                else if (number > secret){
                    System.out.println("Too High!");}
                else {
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