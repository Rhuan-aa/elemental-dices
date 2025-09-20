package com.rhuanaab.elementaldices.entity;

import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
public class Game {
    private final UUID gameId;
    private final Player playerOne;
    private final Player playerTwo;
    @Setter
    private Player actualPLayer;
    @Setter
    private Player winner;

    public Game(UUID gameId, Player playerOne, Player playerTwo, Player actualPLayer) {
        this.gameId = UUID.randomUUID();
        this.playerOne = playerOne;
        this.playerTwo = playerTwo;
        this.actualPLayer = actualPLayer;
    }

    public boolean playDice(DiceType dice, Player opponentPlayer){
        switch (dice) {
            case FIRE -> opponentPlayer.decreaseLifePoints(rollFireDice(opponentPlayer));
            case WATER -> actualPLayer.setGuardUp(true);
            case EARTH -> actualPLayer.increaseLifePoints(15);
        }

        if (isDefeated(opponentPlayer)){
            winner = actualPLayer;
            return true;
        }

        setActualPLayer(opponentPlayer);
        return false;
    }

    private int rollFireDice(Player opponentPlayer){
        if (opponentPlayer.isGuardUp()) {
            opponentPlayer.setGuardUp(false);
            return 0;
        };
        return 25;
    }

    private boolean isDefeated(Player opponentPlayer) {
        return opponentPlayer.getLifePoints() <= 0;
    }
}
