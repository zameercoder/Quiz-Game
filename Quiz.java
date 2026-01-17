package com.app.quiz.entities;


import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Quiz {

    ArrayList<Question> mQuestions;
    Participant participant;
    Scanner sc = new Scanner(System.in);
    int[] prizePool = new int[]{
            1000, 2500, 5000, 10000, 25000, 50000, 100000, 250000, 350000, 500000
    };

    int currQues;

    public Quiz(Participant participant) {
        this.participant = participant;
    }

    public Quiz(ArrayList<Question> questions, Participant participant) {
        this.mQuestions = questions;
        this.participant = participant;
    }

    public Quiz() {

    }

    public Quiz(ArrayList<Question> qs) {
        this.mQuestions = qs;
    }

    public void takeInfo() {
        Scanner scanner = this.sc;
        System.out.println("WELCOME TO THE QUIZ");
        System.out.print("Please enter your name: ");
        String name = scanner.nextLine();
        System.out.print("Please enter your age: ");
        int age = -1;
        try {
            age = sc.nextInt();
        } catch (InputMismatchException e) {
            System.err.println("Enter a valid *NUMERIC* value -_-");
        }
        sc.nextLine();

        Participant p = new Participant(name, age);
        this.participant = p;
    }

    public void invalidOption() {

        System.err.println("Invalid option");
        System.err.println("Quitting game....");
        System.out.println("Thank you.....");
        System.exit(0);
    }

    public void start() {

        takeInfo();
        System.out.println("Welcome " + this.participant.getName());
        boolean consent = askInfoYN("Do you want to proceed playing the game (Y/N)?");
        if (consent) {
            generatePrizePool();
            displayRules();

            while (currQues < mQuestions.size())
                showQuestion(mQuestions, currQues++);

            System.out.println("Thanks for playing!!!");
            System.out.println("Totally you won: " + this.participant.getAmountWon());
            

        } else {
            System.exit(0);
        }
    }

    public void showQuestion(ArrayList<Question> questions, int questionNo) {
        System.out.println("Question " + (questionNo + 1));
        Question q = questions.get(questionNo);
        ArrayList<Answer> ans = q.getAnswers();

        System.out.println(q.getQuestion());
        for (int i = 0; i < ans.size(); i++) {
            System.out.println((i + 1) + ". " + ans.get(i).getAnswer());
        }

        boolean valid = false;
        int userChoice = -1;

        while (!valid) {
            try {
                System.out.print("Enter your answer (1-4), 'L' for lifeline, or -2 to quit: ");
                String input = sc.nextLine().trim();

                if (input.equalsIgnoreCase("L")) {
                    int lifelineResult = useLifeline(questions, questionNo);
                    if (lifelineResult == -5) return;  // Swap question, retry
                    userChoice = lifelineResult;
                } else {
                    userChoice = Integer.parseInt(input);
                }



                if (userChoice == -2) {
                    System.out.println("So far, you've won: " + this.participant.getAmountWon());
                    System.out.println("Thank you for playing!");
                    System.exit(0);
                }

                if (userChoice == -1) {
                    System.out.println("press enter to continue");
                    sc.nextLine();
                    showQuestion(questions, questionNo);
                    continue;
                }

                if (userChoice >= 1 && userChoice <= ans.size()) {
                    valid = true;
                } else {
                    System.err.println("Invalid option! Choose a valid number between 1-4.");
                }
            } catch (NumberFormatException e) {
                System.err.println("Invalid input! Enter a number or 'L' for lifeline.");
            }
        }

        if (ans.get(userChoice - 1).isCorrect()) {
            System.out.println("Correct!");
            System.out.println("You won: " + prizePool[questionNo]);
            this.participant.amountWon += prizePool[questionNo];
            System.out.println("Press Enter to continue...");
            sc.nextLine();
        } else {
            System.out.println("Wrong answer! Game over.");
            System.out.println("You won: " + this.participant.getAmountWon());
            System.out.println("Better Luck Play Next Time");
            System.exit(0);
        }
    }


    public int useLifeline(ArrayList<Question> questions, int questionNo) {
        Question q = questions.get(questionNo);
        ArrayList<Answer> ans = q.getAnswers();

        if (!this.participant.isEligibleForAnyLifeline()) {
            System.out.println("No lifelines left!");
            return -1;
        }

        boolean valid = false;
        int chosenLifeline = -1;

        while (!valid) {
            System.out.println("Available Lifelines:");
            if (this.participant.isEligibleForAPoll()) System.out.println("1. Audience Poll");
            if (this.participant.isEligibleFor5050()) System.out.println("2. 50-50");
            if (this.participant.isEligibleForSwap()) System.out.println("3. Swap Question");
            System.out.println("Enter lifeline number or -1 to return: ");

            try {
                chosenLifeline = sc.nextInt();
                sc.nextLine();

                switch (chosenLifeline) {
                    case 1:
                        if (this.participant.isEligibleForAPoll()) {
                            System.out.println("Using Audience Poll...");
                            this.participant.lifelines.get(0).consume(ans, this.participant);
                            this.participant.setEligibleForAPoll(false);
                            valid = true;
                        } else System.out.println("Lifeline not available! Choose another.");
                        break;
                    case 2:
                        if (this.participant.isEligibleFor5050()) {
                            System.out.println("Using 50-50...");
                            questions.get(questionNo).setAnswers(this.participant.lifelines.get(1).consume(ans, this.participant));
                            this.participant.setEligibleFor5050(false);
                            valid = true;
                        } else System.out.println("Lifeline not available! Choose another.");
                        break;
                    case 3:
                        if (this.participant.isEligibleForSwap()) {
                            System.out.println("Swapping question...");
                            this.participant.setEligibleForSwap(false);
                            System.out.println("You won: " + prizePool[questionNo]);
                            this.participant.amountWon += prizePool[questionNo];
                            return -5;
                        } else System.out.println("Lifeline not available! Choose another.");
                        break;
                    case -1:
                        System.out.println("Skipping lifeline...");
                        return -1;
                    default:
                        System.out.println("Invalid lifeline choice.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Please enter a number.");
                sc.nextLine();
            }
        }

        System.out.print("Enter the correct answer (number, -2 to quit): ");
        return sc.nextInt();
    }

    public boolean askInfoYN(String question) {
        System.out.print(question);

        String consentStr = sc.nextLine();
        if (consentStr.equalsIgnoreCase("y")) {
            return true;
        } else if (consentStr.equalsIgnoreCase("n")) {
            return false;
        } else {
            invalidOption();
        }
        return false;
    }

    public void displayRules() {
        System.out.println("Rules of the quiz gamed");
        System.out.println("> Answer the question correctly to win a prize");
        System.out.println("> You have 3 lifelines (50-50, Audience Poll, Swap)");
        System.out.println("> Lifelines can be used only once.");
        System.out.println("> A wrong answer will terminate the game with the prize you have won.");
        System.out.println("> Good luck!");
    }

    public void generatePrizePool() {
        int initial = 500;
        ArrayList<Integer> pool = new ArrayList<>();
        pool.add(initial);
        for (int i = 0; i < this.mQuestions.size(); i++) {
            pool.add(initial * 2);
            initial = initial * 2;
        }
        this.prizePool = pool.stream().mapToInt(Integer::intValue).toArray();
    }

}
