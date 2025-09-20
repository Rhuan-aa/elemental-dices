package com.rhuanaab.elementaldices.service;

import com.rhuanaab.elementaldices.entity.DiceType;
import com.rhuanaab.elementaldices.entity.Game;
import com.rhuanaab.elementaldices.entity.Player;
import com.rhuanaab.elementaldices.persistence.PlayRequest;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.messaging.simp.SimpMessagingTemplate;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class GameService {
    private final Map<UUID, Game> activeGames = new ConcurrentHashMap<>();
    private final SimpMessagingTemplate simpMessagingTemplate;

    public GameService(SimpMessagingTemplate simpMessagingTemplate) {
        this.simpMessagingTemplate = simpMessagingTemplate;
    }

    @RabbitListener(queues = "game-queue-#")
    public void processGameAction(PlayRequest request){
        Game game = activeGames.get(request.gameId());
        game.getActualPLayer().play(DiceType.valueOf(request.diceType()));
        if (game.playDice(
                DiceType.valueOf(request.diceType()),
                findOpponentByActualId(request.playerId(),game))
        ) {
            activeGames.remove(request.gameId());
            game.setActualPLayer(null);
        }
        simpMessagingTemplate.convertAndSend("/topic/game/" + request.gameId(), game);
    }

    private Player findOpponentByActualId(UUID id, Game game) {
        if (id.equals(game.getPlayerOne().getPlayerId())) return game.getPlayerTwo();
        if (id.equals(game.getPlayerTwo().getPlayerId())) return game.getPlayerOne();
        throw new RuntimeException("ERRO: id não existente nesse jogo");
    }
}
