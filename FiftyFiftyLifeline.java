package com.app.quiz.entities;

import java.util.ArrayList;
public class FiftyFiftyLifeline implements Lifeline{
    LifelineType lifelineType = LifelineType.FIFTY_FIFTY;

    public LifelineType getLifelineType() {
		return lifelineType;
	}


	public void setLifelineType(LifelineType lifelineType) {
		this.lifelineType = lifelineType;
	}
    @Override
    public ArrayList<Answer> consume(ArrayList<Answer> answers, Participant participant) {
        ArrayList<Answer> incorrect = new ArrayList<>();
        
        ArrayList<Answer> rem = new ArrayList<>();
        
        try{
        int corrIndex = -1;
        for ( int i = 0;  i< answers.size(); i++) {
        	if (answers.get(i).isCorrect()) {    
            	corrIndex = i;
            
            } else {
                incorrect.add(answers.get(i));
            }
        }
        rem.add(answers.get(corrIndex));

        int rndIndex = (int) (Math.random() * incorrect.size());
        System.out.println(rndIndex);
        if (!incorrect.isEmpty()) {
        	
            rem.add(incorrect.get( rndIndex  ));

        }
        
        System.out.println("After 50/50 options: ");
        for (int i  = 0; i < rem.size(); i++) {
        	System.out.println((i+1) + " " + rem.get(i).getAnswer());
        }   
        } catch (Exception e) {
            e.printStackTrace();
        }     
        return rem;
    }
}
