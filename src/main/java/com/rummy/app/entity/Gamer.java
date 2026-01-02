package com.rummy.app.entity;

import java.time.Instant;

public class Gamer {

    private final String playerId;
    private boolean connected;
    private Instant lastSeen;

    public Gamer(String playerId) {
        this.playerId = playerId;
        this.connected = true;
        this.lastSeen = Instant.now();
    }

    public String getPlayerId() {
        return playerId;
    }

    public boolean isConnected() {
        return connected;
    }

    public void setConnected(boolean connected) {
        this.connected = connected;
        this.lastSeen = Instant.now(); // update last seen on disconnect/connect
    }

    public Instant getLastSeen() {
        return lastSeen;
    }
}
