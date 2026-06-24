cpackage project2;

//public class Quizgame {

	//public static void main(String[] args) {
		// TODO Auto-generated method stub

	//}

//}


import java.util.Scanner;

/**
 * QuizGame.java
 * 
 * A simple console-based quiz game that asks the user five multiple-choice questions,
 * validates input, checks answers, and calculates the final score.
 */
public class QuizGame {

    public static void main(String[] args) {

        // Create Scanner object for user input
        Scanner scanner = new Scanner(System.in);

        // Variable to track correct answers
        int correctAnswers = 0;

        // Store correct answers
        char[] answers = {'C', 'B', 'D', 'A', 'C'};

        // Store questions
        String[] questions = {
                "Question 1: What is the capital of France?",
                "Question 2: Which language is used for Android development?",
                "Question 3: What does CPU stand for?",
                "Question 4: Which data type is used to store true/false values in Java?",
                "Question 5: Which keyword is used to define a class in Java?"
        };

        // Store options
        String[][] options = {
                {"A. Berlin", "B. Madrid", "C. Paris", "D. Rome"},
                {"A. Python", "B. Java", "C. C++", "D. Swift"},
                {"A. Central Process Unit", "B. Computer Personal Unit", "C. Central Processor Utility", "D. Central Processing Unit"},
                {"A. boolean", "B. int", "C. String", "D. char"},
                {"A. function", "B. method", "C. class", "D. define"}
        };

        // Loop through all questions
        for (int i = 0; i < questions.length; i++) {

            System.out.println(questions[i]);

            // Display options
            for (int j = 0; j < options[i].length; j++) {
                System.out.println(options[i][j]);
            }

            char userAnswer;

            // Input validation loop
            while (true) {
                System.out.print("Enter your answer (A, B, C, or D): ");
                String input = scanner.nextLine().toUpperCase();

                // Validate input using if statement
                if (input.length() == 1 &&
                        (input.charAt(0) == 'A' ||
                         input.charAt(0) == 'B' ||
                         input.charAt(0) == 'C' ||
                         input.charAt(0) == 'D')) {

                    userAnswer = input.charAt(0);
                    break;
                } else {
                    System.out.println("Invalid input! Please enter A, B, C, or D.");
                }
            }

            // Compare answer using switch-case
            switch (userAnswer) {
                case 'A':
                case 'B':
                case 'C':
                case 'D':
                    if (userAnswer == answers[i]) {
                        System.out.println("Correct!\n");
                        correctAnswers++;
                    } else {
                        System.out.println("Wrong! Correct answer is " + answers[i] + ".\n");
                    }
                    break;
                default:
                    // This should never occur due to validation
                    System.out.println("Unexpected error.");
            }
        }

        // Calculate percentage score
        double percentage = (correctAnswers / 5.0) * 100;

        // Display final results
        System.out.println("Quiz Completed!");
        System.out.println("You scored " + correctAnswers + " out of 5");
        System.out.println("Final Score: " + percentage + "%");

        // Close scanner
        scanner.close();
    }
}

