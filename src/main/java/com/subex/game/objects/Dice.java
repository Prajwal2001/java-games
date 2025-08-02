package com.subex.game.objects;

import java.util.Random;

public class Dice {
    private static final Random randomDiceRoll = new Random();

    public static int roll() {
        return 1 + randomDiceRoll.nextInt(6);
    }
}
