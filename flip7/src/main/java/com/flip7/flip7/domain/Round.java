package com.flip7.flip7.domain;

import java.util.List;

public class Round {

    private static final int SEVEN_CARDS_BONUS = 15;
    private static final int WINNING_SCORE = 200;

    private final List<Player> players;
    private final Deck deck;
    private final int roundNumber;
    private int currentPlayerIndex;
    private boolean finished;

    public Round(List<Player> players, Deck deck, int roundNumber, int startingPlayerIndex) {
        this.players = players;
        this.deck = deck;
        this.roundNumber = roundNumber;
        this.currentPlayerIndex = startingPlayerIndex;
        this.finished = false;
    }

    public Card dealCardToCurrentPlayer() {
        Player player = getCurrentPlayer();

        if (!player.isActive()) {
            throw new IllegalStateException(player.getName() + " is not active in this round");
        }

        if (deck.isEmpty()) {
            throw new IllegalStateException("The deck is empty");
        }

        Card card = deck.dealCard();

        if (player.hasCard(card.getValue())) {
            player.receiveCard(card);
            player.eliminate();
            advanceTurn();
            checkIfRoundIsOver();
            return card;
        }

        player.receiveCard(card);

        if (player.hasSevenUniqueCards()) {
            player.stand();
            advanceTurn();
            checkIfRoundIsOver();
        }

        return card;
    }

    public void standCurrentPlayer() {
        Player player = getCurrentPlayer();

        if (!player.isActive()) {
            throw new IllegalStateException(player.getName() + " is not active in this round");
        }

        if (player.getHand().isEmpty()) {
            throw new IllegalStateException(player.getName() + " must receive at least one card before standing");
        }

        player.stand();
        advanceTurn();
        checkIfRoundIsOver();
    }

    public void calculateScores() {
        for (Player player : players) {
            if (player.isEliminated()) {
                continue;
            }
            int score = player.calculateHandScore();
            if (player.hasSevenUniqueCards()) {
                score += SEVEN_CARDS_BONUS;
            }
            player.addToTotalScore(score);
        }
    }

    private void advanceTurn() {
        int attempts = 0;
        do {
            currentPlayerIndex = (currentPlayerIndex + 1) % players.size();
            attempts++;
        } while (!getCurrentPlayer().isActive() && attempts < players.size());
    }

    private void checkIfRoundIsOver() {
        boolean allDone = players.stream().noneMatch(Player::isActive);
        if (allDone) {
            finished = true;
        }
    }

    public boolean isFinished() {
        return finished;
    }

    public boolean shouldGameEnd() {
        return players.stream().anyMatch(p -> p.getTotalScore() >= WINNING_SCORE);
    }

    public Player getCurrentPlayer() {
        return players.get(currentPlayerIndex);
    }

    public int getRoundNumber() {
        return roundNumber;
    }

    public List<Player> getPlayers() {
        return players;
    }
}