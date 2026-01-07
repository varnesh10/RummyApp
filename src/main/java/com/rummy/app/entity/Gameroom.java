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

    // Add a new gamer
    public void addGamer(Gamer gamer) {
        gamers.put(gamer.getGamerId(), gamer);
    }

    // Get a gamer by ID
    public Optional<Gamer> getGamer(String gamerId) {
        return Optional.ofNullable(gamers.get(gamerId));
    }

    // Remove a gamer by ID
    public void removeGamer(String gamerId) {
        gamers.remove(gamerId);
    }

    // Get all gamers
    public Collection<Gamer> getGamers() {
        return gamers.values();
    }

    // Check if room is empty
    public boolean isEmpty() {
        return gamers.isEmpty();
    }
}
