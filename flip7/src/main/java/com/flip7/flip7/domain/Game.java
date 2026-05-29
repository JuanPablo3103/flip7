package com.flip7.flip7.domain;

import java.util.ArrayList;
import java.util.List;

public class Game {

    private final List<Player> players;
    private Deck deck;
    private final List<Round> rounds;
    private int currentRoundNumber;
    private int startingPlayerIndex;
    private boolean finished;

    public Game(List<String> playerNames) {
        if (playerNames == null || playerNames.size() < 4) {
            throw new IllegalArgumentException("A game requires at least 4 players");
        }
        this.players = new ArrayList<>();
        for (String name : playerNames) {
            players.add(new Player(name));
        }
        this.deck = new Deck();
        this.rounds = new ArrayList<>();
        this.currentRoundNumber = 0;
        this.startingPlayerIndex = 0;
        this.finished = false;
    }

    public Round startNextRound() {
        if (finished) {
            throw new IllegalStateException("The game is already finished");
        }

        for (Player player : players) {
            player.resetForNewRound();
        }

        if (deck.isEmpty()) {
            deck = new Deck();
        }

        currentRoundNumber++;

        Round round = new Round(players, deck, currentRoundNumber, startingPlayerIndex);
        rounds.add(round);
        return round;
    }

    public void finishCurrentRound(Round round) {
        round.calculateScores();

        if (round.shouldGameEnd()) {
            finished = true;
        }

        startingPlayerIndex = (startingPlayerIndex + 1) % players.size();
    }

    public Player getWinner() {
        if (!finished) {
            return null;
        }
        return players.stream()
                .max((a, b) -> Integer.compare(a.getTotalScore(), b.getTotalScore()))
                .orElse(null);
    }

    public List<Player> getPlayers() { return players; }
    public List<Round> getRounds() { return rounds; }
    public boolean isFinished() { return finished; }
    public int getCurrentRoundNumber() { return currentRoundNumber; }
    public Deck getDeck() { return deck; }
}