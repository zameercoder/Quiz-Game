package com.app.quiz.entities;

import java.util.ArrayList;

public class Question {
    String question;
    ArrayList<Answer> answers;

    public Question(String q) {
        this.question = q;
    }

    public String getQuestion() {
        return question;
    }

    public void setQuestion(String question) {
        this.question = question;
    }

    public ArrayList<Answer> getAnswers() {
        return answers;
    }

    public void setAnswers(ArrayList<Answer> answers) {
        this.answers = answers;
    }

    public Question(String question, ArrayList<Answer> answers) {
        this.question = question;
        this.answers = answers;
    }
}
