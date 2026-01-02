package com.rummy.app.service;

import com.rummy.app.entity.Gameroom;
import com.rummy.app.entity.Gamer;
import com.rummy.app.repository.GameRoomRepository;
import org.springframework.stereotype.Service;

@Service
public class PlayerConnectionService {

    private final GameRoomRepository repo;

    public PlayerConnectionService(GameRoomRepository repo) {
        this.repo = repo;
    }

    // Player connected (or reconnected)
    public void connect(String roomId, String playerId) {

        Gameroom room = repo.getOrCreate(roomId);

        Gamer gamer = room.getGamer(playerId).orElse(null);

        if (gamer != null) {
            // Rejoin
            gamer.setConnected(true);
        } else {
            // First join
            room.addGamer(new Gamer(playerId));
        }
    }

    // Player disconnected
    public void disconnect(String roomId, String playerId) {

        Gameroom room = repo.find(roomId).orElse(null);

        if (room != null) {
            Gamer gamer = room.getGamer(playerId).orElse(null);
            if (gamer != null) {
                gamer.setConnected(false);
            }
        }
    }
}
