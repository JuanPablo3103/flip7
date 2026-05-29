package com.flip7.flip7.domain;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CardTest {

    @Test
    void cardShouldStoreItsValue() {
        Card card = new Card(5);
        assertEquals(5, card.getValue());
    }

    @Test
    void cardWithZeroValueShouldBeValid() {
        Card card = new Card(0);
        assertEquals(0, card.getValue());
    }

    @Test
    void cardWithMaxValueShouldBeValid() {
        Card card = new Card(12);
        assertEquals(12, card.getValue());
    }

    @Test
    void toStringShouldShowCardValue() {
        Card card = new Card(7);
        assertEquals("Card(7)", card.toString());
    }
}