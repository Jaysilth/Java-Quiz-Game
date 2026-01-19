import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        // JAVA QUIZ GAME

        // Array that stores all the quiz questions
        String[] questions = {
                "1. What part of the computer is the brain?",
                "2. Who is the richest man right now?",
                "3. Who is kakarot?",
                "4. Who is known as the 9 tail fox demon?",
                "5. What programming language is this?"
        };

        // 2D array that stores the options for each question
        // Each row corresponds to the options of one question
        String[][] options = {
                {"1. motherboard", "2. cpu"},
                {"1. elon musk", "2. trump donald"},
                {"1. vegeta", "2. goku"},
                {"1. ino", "2. naruto"},
                {"1. python", "2. java"}
        };

        // Array that stores the correct answers
        // The numbers match the option numbers (1 or 2)
        int[] answers = {2, 1, 2, 2, 2};

        int score = 0;   // keeps track of correct answers
        int guess;       // stores user's input

        // Scanner object to read input from the user
        Scanner scanner = new Scanner(System.in);

        // Welcome message
        System.out.println("******************************");
        System.out.println("Welcome to the Java Quiz Game!");
        System.out.println("******************************");

        // Loop through each question
        for (int i = 0; i < questions.length; i++) {

            // Display the current question
            System.out.println(questions[i]);

            // Display the options for the current question
            for (String option : options[i]) {
                System.out.println(option);
            }

            // Ask the user for their answer
            System.out.print("Enter your guess: ");
            guess = scanner.nextInt();

            // Check if the user's guess is correct
            if (guess == answers[i]) {
                System.out.println("********");
                System.out.println("CORRECT!");
                System.out.println("********");
                score++; // increase score if correct
            } else {
                System.out.println("******");
                System.out.println("WRONG!");
                System.out.println("******");
            }
        }

        // Display final score
        System.out.println("Your final score is: " + score + " out of " + questions.length);

        // Close the scanner
        scanner.close();
    }
}
