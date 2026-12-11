package com.example.whackamole;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Leaderboard {
    private static Leaderboard leaderboardInstance;
    private static final int MAX_LEADERBOARD_SIZE = 5;
    private List<Player> players;

    private Leaderboard() {
        players = new ArrayList<>();
    }

    public static Leaderboard getInstance() {
        if (leaderboardInstance == null) {
            leaderboardInstance = new Leaderboard();
        }
        return leaderboardInstance;
    }

    public void updateLeaderboard(Player newPlayer) {
        players.add(newPlayer);
        Collections.sort(players, new Comparator<Player>() {
            @Override
            public int compare(Player p1, Player p2) {
                return Integer.compare(p2.getPlayerScore(), p1.getPlayerScore());
            }
        });
        while (players.size() > MAX_LEADERBOARD_SIZE) {
            players.remove(players.size() - 1);
        }
    }

    public List<Player> getLeaderboard() {
        return players;
    }
}