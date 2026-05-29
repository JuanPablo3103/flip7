package com.flip7.flip7.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class DeckTest {

    private Deck deck;

    @BeforeEach
    void setUp() {
        deck = new Deck();
    }

    @Test
    void deckShouldHave79Cards() {
        assertEquals(79, deck.remainingCards());
    }

    @Test
    void deckShouldNotBeEmptyAtStart() {
        assertFalse(deck.isEmpty());
    }

    @Test
    void dealCardShouldReduceDeckByOne() {
        deck.dealCard();
        assertEquals(78, deck.remainingCards());
    }

    @Test
    void deckShouldBeEmptyAfterDealingAllCards() {
        for (int i = 0; i < 79; i++) {
            deck.dealCard();
        }
        assertTrue(deck.isEmpty());
    }

    @Test
    void dealingFromEmptyDeckShouldThrowException() {
        for (int i = 0; i < 79; i++) {
            deck.dealCard();
        }
        assertThrows(IllegalStateException.class, () -> deck.dealCard());
    }

    @Test
    void deckShouldContainCorrectNumberOfEachCard() {
        int[] counts = new int[13];
        for (int i = 0; i < 79; i++) {
            Card card = deck.dealCard();
            counts[card.getValue()]++;
        }
        assertEquals(1, counts[0]);
        assertEquals(1, counts[1]);
        assertEquals(2, counts[2]);
        assertEquals(3, counts[3]);
        assertEquals(4, counts[4]);
        assertEquals(5, counts[5]);
        assertEquals(6, counts[6]);
        assertEquals(7, counts[7]);
        assertEquals(8, counts[8]);
        assertEquals(9, counts[9]);
        assertEquals(10, counts[10]);
        assertEquals(11, counts[11]);
        assertEquals(12, counts[12]);
    }
}