package com.flip7.flip7.domain;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Deck {

    private final List<Card> cards;

    public Deck() {
        cards = new ArrayList<>();
        initialize();
        shuffle();
    }

    private void initialize() {
        // Card 0 appears 1 time, card 1 appears 1 time,
        // card 2 appears 2 times, card 3 appears 3 times... card 12 appears 12 times
        for (int value = 0; value <= 12; value++) {
            int quantity = (value == 0) ? 1 : value;
            for (int i = 0; i < quantity; i++) {
                cards.add(new Card(value));
            }
        }
    }

    private void shuffle() {
        Collections.shuffle(cards);
    }

    public Card dealCard() {
        if (isEmpty()) {
            throw new IllegalStateException("The deck has no more cards");
        }
        return cards.remove(cards.size() - 1);
    }

    public boolean isEmpty() {
        return cards.isEmpty();
    }

    public int remainingCards() {
        return cards.size();
    }
}