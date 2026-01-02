package com.rummy.app.service;

import com.rummy.app.entity.Gameroom;
import com.rummy.app.entity.Gamer;
import com.rummy.app.repository.GameRoomRepository;
import org.springframework.stereotype.Service;

@Service
public class DisconnectionDetectionService {

    private final GameRoomRepository roomRepository;

    public DisconnectionDetectionService(GameRoomRepository roomRepository) {
        this.roomRepository = roomRepository;
    }

    // Player connected (or reconnected)
    public void onConnect(String roomId, String playerId) {

        Gameroom room = roomRepository.getOrCreate(roomId);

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
    public void onDisconnect(String roomId, String playerId) {

        Gameroom room = roomRepository.find(roomId).orElse(null);

        if (room != null) {
            Gamer gamer = room.getGamer(playerId).orElse(null);
            if (gamer != null) {
                gamer.setConnected(false);
            }
        }
    }
}
