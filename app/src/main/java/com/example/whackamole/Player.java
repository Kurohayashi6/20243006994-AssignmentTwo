package com.example.whackamole;

public class Player {
    private String playerName;
    private String playerAvatar;
    private int playerScore;

    public Player(String playerName, String playerAvatar, int playerScore) {
        this.playerName = playerName;
        this.playerAvatar = playerAvatar;
        this.playerScore = playerScore;
    }

    public String getPlayerName() { return playerName; }
    public String getPlayerAvatar() { return playerAvatar; }
    public int getPlayerScore() { return playerScore; }
}