package com.rummy.app.controller;

import com.rummy.app.entity.Gameroom;
import com.rummy.app.service.GameroomService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;

@RestController
@RequestMapping("/api/game")
@Tag(name = "Game Room Controller", description = "Endpoints for creating/joining game rooms")
public class GameroomController {

    private final GameroomService gameRoomService;

    public GameroomController(GameroomService gameRoomService) {
        this.gameRoomService = gameRoomService;
    }

    @GetMapping("/rooms")
    @Operation(summary = "Get all game rooms")
    public Collection<Gameroom> getAllRooms() {
        return gameRoomService.getAllRooms();
    }

    @PostMapping("/create")
    @Operation(summary = "Create a new game room")
    public Gameroom createRoom(@RequestParam String roomId) {
        return gameRoomService.createRoom(roomId);
    }
}
