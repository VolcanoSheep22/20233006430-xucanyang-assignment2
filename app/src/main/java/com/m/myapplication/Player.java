package com.m.myapplication;

import android.graphics.drawable.Drawable;

public class Player implements Comparable<Player> {
    private String playerName;
    private int playerScore;
    private Drawable playerAvatar;

    public Player(String name, Drawable avatar, int score) {
        this.playerName = name;
        this.playerAvatar = avatar;
        this.playerScore = score;
    }

    public String getPlayerName() { return playerName; }
    public Drawable getPlayerAvatar() { return playerAvatar; }
    public int getPlayerScore() { return playerScore; }

    @Override
    public int compareTo(Player other) {
        return Integer.compare(other.playerScore, this.playerScore);
    }
}