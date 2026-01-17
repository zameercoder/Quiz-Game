package com.app.quiz.entities;

import java.util.ArrayList;

public class AudiencePollLifeline implements Lifeline{

    LifelineType lifelineType = LifelineType.AUDIENCE_POLL;
    

    public LifelineType getLifelineType() {
		return lifelineType;
	}


	public void setLifelineType(LifelineType lifelineType) {
		this.lifelineType = lifelineType;
	}


	@Override
    public ArrayList<Answer> consume(ArrayList<Answer> answers, Participant participant) {
        int corrIndex = -1;
        for ( int i = 0;  i< answers.size(); i++) {
        	if (answers.get(i).isCorrect()) {
            	corrIndex = i;
                break;
            }
        }

        int correctPercentage = 70;
        int otherPercentage = (100-correctPercentage)/(answers.size()-1);

        System.out.println("Audience Poll Results");
        for (int i =0 ;  i< answers.size(); i++) {
        	if (i==corrIndex) {
            	System.out.println(answers.get(i).getAnswer() + ": " + correctPercentage + "%");
            } else {
                System.out.println(answers.get(i).getAnswer() + ": " + otherPercentage + "%" );
            }
        }
        return null;
    }
}
