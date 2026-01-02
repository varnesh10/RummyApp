package com.rummy.app.repository;

import com.rummy.app.entity.Gameroom;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class GameRoomRepository {

    private final Map<String, Gameroom> rooms = new ConcurrentHashMap<>();

    public Gameroom getOrCreate(String roomId) {
        return rooms.computeIfAbsent(roomId, Gameroom::new);
    }

    public Optional<Gameroom> find(String roomId) {
        return Optional.ofNullable(rooms.get(roomId));
    }

    public void remove(String roomId) {
        rooms.remove(roomId);
    }

    public Collection<Gameroom> findAll() {
        return rooms.values();
    }
}
