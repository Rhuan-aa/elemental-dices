package com.rhuanaab.elementaldices.persistence;

import java.util.UUID;

public record PlayRequest(UUID gameId, UUID playerId, String diceType) {}
