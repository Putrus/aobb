package com.codingame.game;

public enum Phase {
    HERO_HIRING(1, "Hero Hiring"),
    CREATURE_RECRUITMENT(2, "Creature Recruitment"),
    COMBAT(9, "Combat");

    private final int startTurn;
    private final String displayName;

    Phase(int startTurn, String displayName) {
        this.startTurn = startTurn;
        this.displayName = displayName;
    }

    public int getStartTurn() {
        return startTurn;
    }

    public String getDisplayName() {
        return displayName;
    }

    public static Phase fromTurn(int turn) {
        if (turn == HERO_HIRING.startTurn) {
            return HERO_HIRING;
        } else if (turn == CREATURE_RECRUITMENT.startTurn) {
            return CREATURE_RECRUITMENT;
        }
        return COMBAT;
    }

    public boolean isStartingAt(int turn) {
        return this.startTurn == turn;
    }
}