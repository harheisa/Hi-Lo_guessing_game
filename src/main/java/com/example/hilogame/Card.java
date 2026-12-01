package com.example.hilogame;

class Card {
    private final String rank;
    private final String suit;
    private final int value;

    public Card(String rank, String suit, int value) {
        this.rank = rank;
        this.suit = suit;
        this.value = value;
    }

    public int getVal() { return value; }
    public String getRank() { return rank; }
    public String getSuit() { return suit; }
    public boolean isRed() { return suit.equals("♥") || suit.equals("♦"); }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Card other = (Card) obj;
        return this.rank.equals(other.rank) && this.suit.equals(other.suit);
    }
}
