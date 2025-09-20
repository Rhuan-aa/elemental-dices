package com.rhuanaab.elementaldices.entity;

import lombok.Getter;
import lombok.Setter;

import java.util.*;

@Getter
@Setter
public class Player {
    private UUID playerId;
    private String name;
    private int lifePoints;
    private boolean isGuardUp;
    private List<DiceType> diceHand  = new ArrayList<>(3);
    private static Random random = new Random();

    public Player(UUID id, String name, int lifePoints) {
        this.playerId = id;
        this.name = name;
        this.lifePoints = lifePoints;
        isGuardUp = false;
        generateHand();
    }

    public void increaseLifePoints(int value){
        lifePoints = Math.max(lifePoints + value, 100);
    }

    public void decreaseLifePoints(int value){
        lifePoints = Math.min(lifePoints - value, 0);
    }

    public void drawDice() {
        int diceNumber = random.nextInt(3);
        diceHand.add(DiceType.diceOf(diceNumber));
    }

    private void generateHand() {
        for (int i = 0; i < 3; i++){
            drawDice();
        }
    }

    public void play(DiceType dice) {
        if (!diceHand.contains(dice))
            throw new NoSuchElementException("Dado não existe na mão");
        diceHand.remove(dice);
    }
}
