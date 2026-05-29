package com.flip7.flip7.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PlayerTest {

    private Player player;

    @BeforeEach
    void setUp() {
        player = new Player("Alice");
    }

    @Test
    void playerShouldHaveCorrectName() {
        assertEquals("Alice", player.getName());
    }

    @Test
    void playerShouldStartWithZeroScore() {
        assertEquals(0, player.getTotalScore());
    }

    @Test
    void playerShouldStartActive() {
        assertTrue(player.isActive());
    }

    @Test
    void playerShouldReceiveCard() {
        player.receiveCard(new Card(5));
        assertEquals(1, player.getHand().size());
    }

    @Test
    void playerShouldDetectDuplicateCard() {
        player.receiveCard(new Card(5));
        assertTrue(player.hasCard(5));
    }

    @Test
    void playerShouldNotDetectCardNotInHand() {
        player.receiveCard(new Card(5));
        assertFalse(player.hasCard(3));
    }

    @Test
    void playerShouldCalculateHandScore() {
        player.receiveCard(new Card(3));
        player.receiveCard(new Card(7));
        player.receiveCard(new Card(2));
        assertEquals(12, player.calculateHandScore());
    }

    @Test
    void playerShouldDetectSevenUniqueCards() {
        player.receiveCard(new Card(1));
        player.receiveCard(new Card(2));
        player.receiveCard(new Card(3));
        player.receiveCard(new Card(4));
        player.receiveCard(new Card(5));
        player.receiveCard(new Card(6));
        player.receiveCard(new Card(7));
        assertTrue(player.hasSevenUniqueCards());
    }

    @Test
    void playerShouldNotDetectSevenUniqueCardsWithDuplicates() {
        player.receiveCard(new Card(1));
        player.receiveCard(new Card(1));
        player.receiveCard(new Card(2));
        player.receiveCard(new Card(3));
        player.receiveCard(new Card(4));
        player.receiveCard(new Card(5));
        player.receiveCard(new Card(6));
        assertFalse(player.hasSevenUniqueCards());
    }

    @Test
    void playerShouldStand() {
        player.stand();
        assertTrue(player.isStanding());
        assertFalse(player.isActive());
    }

    @Test
    void playerShouldBeEliminated() {
        player.eliminate();
        assertTrue(player.isEliminated());
        assertFalse(player.isActive());
    }

    @Test
    void playerShouldAccumulateScore() {
        player.addToTotalScore(10);
        player.addToTotalScore(15);
        assertEquals(25, player.getTotalScore());
    }

    @Test
    void playerShouldResetForNewRound() {
        player.receiveCard(new Card(5));
        player.stand();
        player.addToTotalScore(20);
        player.resetForNewRound();
        assertTrue(player.getHand().isEmpty());
        assertFalse(player.isStanding());
        assertFalse(player.isEliminated());
        assertEquals(20, player.getTotalScore());
    }
}