package com.codingame.game;

import java.util.Random;

public class Hero {
    private int owner;
    private int attack;
    private int defense;
    private int spellPower;
    private int knowledge;
    private int mana;

    public Hero(int attack, int defense, int spellPower, int knowledge, int mana) {
        this.owner = -1;
        this.attack = attack;
        this.defense = defense;
        this.spellPower = spellPower;
        this.knowledge = knowledge;
        this.mana = mana;
    }

    public static Hero createRandom(int owner, Random random) {
        if (random == null) {
            random = new Random();
        }

        int attack = 1 + random.nextInt(10);
        int defense = 1 + random.nextInt(10);
        int spellPower = 1 + random.nextInt(10);
        int knowledge = 1 + random.nextInt(10);
        int mana = knowledge * 10;

        return new Hero(attack, defense, spellPower, knowledge, mana);
    }

    public String toPlayerInput() {
        return String.format("%d %d %d %d %d %d",
                owner, attack, defense, spellPower, knowledge, mana);
    }

    public void setOwner(int owner) {
        this.owner = owner;
    }
}
