package com.rhuanaab.elementaldices.controller;

import com.rhuanaab.elementaldices.persistence.PlayRequest;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.stereotype.Controller;

@Controller
public class GameController {
    private final RabbitTemplate rabbitTemplate;

    public GameController(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    @MessageMapping("/game/{gameId}/play")
    public void playDice(PlayRequest request) {
        rabbitTemplate.convertAndSend("game-queue-" + request.gameId(), request);
    }
}
