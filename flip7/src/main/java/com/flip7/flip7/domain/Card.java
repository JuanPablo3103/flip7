package com.flip7.flip7.domain;

public class Card {

    private final int value;

    public Card(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }

    @Override
    public String toString() {
        return "Card(" + value + ")";
    }
}