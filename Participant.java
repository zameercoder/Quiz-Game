package com.app.quiz.entities;

import java.util.ArrayList;

public class Participant{
    String name;
    ArrayList<Lifeline> lifelines;
    
    public Participant(String name, int age) {
        this.name = name;
        this.age = age;
        this.lifelines = new ArrayList<>();
        this.lifelines.add(new AudiencePollLifeline());
        this.lifelines.add(new FiftyFiftyLifeline());
        this.lifelines.add(new SwapLifeline());
    }

    public Participant() {

    }

    int age;

    boolean eligibleForAPoll= true;
    boolean eligibleFor5050 = true;

    public boolean isEligibleForSwap() {
        return eligibleForSwap;
    }

    public void setEligibleForSwap(boolean eligibleForSwap) {
       this.eligibleForSwap = eligibleForSwap;
    }

    boolean eligibleForSwap = true;

    int amountWon;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public boolean isEligibleForAPoll() {
        return eligibleForAPoll;
    }

    public void setEligibleForAPoll(boolean eligibleForAPoll) {
        this.eligibleForAPoll = eligibleForAPoll;
    }

    public boolean isEligibleFor5050() {
        return eligibleFor5050;
    }

    public void setEligibleFor5050(boolean eligibleFor5050) {
        this.eligibleFor5050 = eligibleFor5050;
    }

    public int getAmountWon() {
        return amountWon;
    }

    public void setAmountWon(int amountWon) {
        this.amountWon = amountWon;
    }


    public boolean isEligibleForAnyLifeline() {
        return this.eligibleFor5050 || this.eligibleForAPoll || this.eligibleForSwap;
    }
}
