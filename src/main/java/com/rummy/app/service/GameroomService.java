package com.rummy.app.service;

import com.rummy.app.entity.Gameroom;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class GameroomService {

    private final Map<String, Gameroom> rooms = new HashMap<>();

    public Gameroom createRoom(String roomId) {
        return rooms.computeIfAbsent(roomId, Gameroom::new);
    }

    public Collection<Gameroom> getAllRooms() {
        return rooms.values();
    }
}
