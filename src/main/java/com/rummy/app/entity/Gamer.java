package com.rummy.app.entity;

import java.time.Instant;

public class Gamer {

    private final String gamerId;
    private boolean connected;
    private Instant lastSeen;

    public Gamer(String gamerId) {
        this.gamerId = gamerId;
        this.connected = true;
        this.lastSeen = Instant.now();
    }

    public String getGamerId() {
        return gamerId;
    }

    public boolean isConnected() {
        return connected;
    }

    public void setConnected(boolean connected) {
        this.connected = connected;
        this.lastSeen = Instant.now();
    }

    public Instant getLastSeen() {
        return lastSeen;
    }

    public void markDisconnected() {
        this.connected = false;
        this.lastSeen = Instant.now();
    }
}
