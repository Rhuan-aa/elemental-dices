package com.rhuanaab.elementaldices.entity;

public enum DiceType {
    FIRE,
    WATER,
    EARTH;

    public int getPoints() {
        if (this == DiceType.EARTH) {
            return 15;
        }
        return 25;
    }

    public static DiceType diceOf(int value) {
        switch (value) {
            case 0 -> {
                return FIRE;
            }
            case 1 -> {
                return WATER;
            }
            default -> {
                return EARTH;
            }
        }
    }
}
