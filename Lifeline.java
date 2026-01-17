package com.app.quiz.entities;

import java.util.ArrayList;

public interface Lifeline {

    ArrayList<Answer> consume(ArrayList<Answer> answers, Participant participant);
}
