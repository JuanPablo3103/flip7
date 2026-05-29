package com.flip7.flip7.domain;

import java.util.ArrayList;
import java.util.List;

public class Player {

    private final String name;
    private final List<Card> hand;
    private int totalScore;
    private boolean standing;
    private boolean eliminated;

    public Player(String name) {
        this.name = name;
        this.hand = new ArrayList<>();
        this.totalScore = 0;
        this.standing = false;
        this.eliminated = false;
    }

    public void receiveCard(Card card) {
        hand.add(card);
    }

    public boolean hasCard(int value) {
        return hand.stream().anyMatch(c -> c.getValue() == value);
    }

    public boolean hasSevenUniqueCards() {
        long uniqueValues = hand.stream()
                .mapToInt(Card::getValue)
                .distinct()
                .count();
        return uniqueValues >= 7;
    }

    public int calculateHandScore() {
        return hand.stream().mapToInt(Card::getValue).sum();
    }

    public void addToTotalScore(int points) {
        totalScore += points;
    }

    public void stand() {
        this.standing = true;
    }

    public void eliminate() {
        this.eliminated = true;
    }

    public void resetForNewRound() {
        hand.clear();
        standing = false;
        eliminated = false;
    }

    public boolean isActive() {
        return !standing && !eliminated;
    }

    public String getName() { return name; }
    public List<Card> getHand() { return hand; }
    public int getTotalScore() { return totalScore; }
    public boolean isStanding() { return standing; }
    public boolean isEliminated() { return eliminated; }
}