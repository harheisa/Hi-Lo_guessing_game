package com.example.hilogame;

class Deck {
    private final String[] ranks = {"A", "2", "3", "4", "5", "6", "7", "8", "9", "10", "J", "Q", "K"};
    private final String[] suits = {"♠", "♥", "♦", "♣"};

    public Card draw() {
        int rIndex = new java.util.Random().nextInt(ranks.length);
        int sIndex = new java.util.Random().nextInt(suits.length);
        return new Card(ranks[rIndex], suits[sIndex], rIndex + 1);
    }
}