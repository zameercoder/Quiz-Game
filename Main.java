package com.app.quiz.main;

import com.app.quiz.entities.Answer;
import com.app.quiz.entities.Question;
import com.app.quiz.entities.Quiz;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Quiz quiz = new Quiz(rd());
        quiz.start();
    }

    public static ArrayList<Question> rd() {
        ArrayList<Question> qs = new ArrayList<>();
        try {
            List<String> list =	Files.readAllLines(Path.of("questions.txt"));
            for (String s  : list ) {
                String[] arr = s.split(",");
                Question q = new Question(arr[0]);
                ArrayList<Answer> answers = new ArrayList<>();
                for (int i  = 1;  i<arr.length ; i++) {
                	Answer a = new Answer(arr[i].split("-")[0]);
                	if (arr[i].split("-")[1].equalsIgnoreCase("t")) {
                    	a.setCorrect(true);
                    } else if (arr[i].split("-")[1].equalsIgnoreCase("f")) {
                    	a.setCorrect(false);
                    } else {
                        System.out.println("Error reading ques-ans from file");
                    }
                    answers.add(a);
                }
                q.setAnswers(answers);                
//            	System.out.println(s.split(" ")[1].split("-")[0]);
                qs.add(q);
            }
            return qs;
        } catch (Exception e ) {
        	// TODO: handle exception
        	e.printStackTrace();
        }

        return null;
    }
}