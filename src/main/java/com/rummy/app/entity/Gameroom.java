package com.rummy.app.entity;

import java.util.Collection;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public class Gameroom {

    private final String roomId;
    private final Map<String, Gamer> gamers = new ConcurrentHashMap<>();

    public Gameroom(String roomId) {
        this.roomId = roomId;
    }

    public String getRoomId() {
        return roomId;
    }

    public void addGamer(Gamer gamer) {
        gamers.put(gamer.getPlayerId(), gamer);
    }

    public Optional<Gamer> getGamer(String playerId) {
        return Optional.ofNullable(gamers.get(playerId));
    }

    public void removeGamer(String playerId) {
        gamers.remove(playerId);
    }

    public Collection<Gamer> getGamers() {
        return gamers.values();
    }

    public boolean isEmpty() {
        return gamers.isEmpty();
    }
}
