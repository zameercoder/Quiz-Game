package com.app.quiz.entities;

import java.util.ArrayList;

/**
 * SwapLifeline
 */
public class SwapLifeline implements Lifeline{


    LifelineType lifelineType = LifelineType.SWAP_QUESTIONS;
    

    public LifelineType getLifelineType() {
		return lifelineType;
	}


	public void setLifelineType(LifelineType lifelineType) {
		this.lifelineType = lifelineType;
	}
	@Override
	public ArrayList<Answer> consume(ArrayList<Answer> answers, Participant participant) {
		// TODO Auto-generated method stub
		throw new UnsupportedOperationException("Unimplemented method 'consume'");
	}

	
}
