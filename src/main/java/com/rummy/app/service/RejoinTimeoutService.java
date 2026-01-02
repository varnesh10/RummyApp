package com.rummy.app.service;

import com.rummy.app.repository.GameRoomRepository;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.Instant;

@Service
public class RejoinTimeoutService {

    private static final Duration TIMEOUT = Duration.ofSeconds(30);
    private final GameRoomRepository repo;

    public RejoinTimeoutService(GameRoomRepository repo) {
        this.repo = repo;
    }

    // Runs every 5 seconds
    @Scheduled(fixedRate = 5000)
    public void cleanupDisconnectedPlayers() {
        Instant now = Instant.now();

        repo.findAll().forEach(room -> {

            // Remove disconnected players past timeout
            room.getGamers().removeIf(gamer ->
                !gamer.isConnected() &&
                Duration.between(gamer.getLastSeen(), now).compareTo(TIMEOUT) > 0
            );

            // Remove empty rooms
            if (room.isEmpty()) {
                repo.remove(room.getRoomId());
            }
        });
    }
}
