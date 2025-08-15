package onlinequizapp;

import java.util.*;

class Question {
    String question;
    String[] options;
    int correctOption; 

    public Question(String question, String[] options, int correctOption) {
        this.question = question;
        this.options = options;
        this.correctOption = correctOption;
    }
}

public class OnlineQuizApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // List to store questions
        List<Question> questions = new ArrayList<>();
        questions.add(new Question("Which language is used for Android development?",
                new String[]{"Java", "Python", "C++", "Ruby"}, 1));
        questions.add(new Question("What is the capital of France?",
                new String[]{"London", "Berlin", "Paris", "Rome"}, 3));
        questions.add(new Question("Which data structure uses FIFO?",
                new String[]{"Stack", "Queue", "Tree", "Graph"}, 2));

        int score = 0;

        System.out.println("===== Welcome to the Online Quiz =====\n");

        // Loop through each question
        for (int i = 0; i < questions.size(); i++) {
            Question q = questions.get(i);
            System.out.println((i + 1) + ". " + q.question);

            // Show options
            for (int j = 0; j < q.options.length; j++) {
                System.out.println("   " + (j + 1) + ") " + q.options[j]);
            }

            // Get answer
            System.out.print("Your answer (1-" + q.options.length + "): ");
            int answer;
            try {
                answer = sc.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Skipping question.\n");
                sc.nextLine(); 
                continue;
            }

            // Check correctness
            if (answer == q.correctOption) {
                System.out.println("Correct!\n");
                score++;
            } else {
                System.out.println("Wrong! Correct answer is: " + q.options[q.correctOption - 1] + "\n");
            }
        }

        // Final score
        System.out.println("===== Quiz Finished! =====");
        System.out.println("Your Score: " + score + "/" + questions.size());

        sc.close();
    }
}

