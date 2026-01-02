package com.rummy.app.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/game")
public class GameroomController {

    @PostMapping("/create/{roomId}")
    public String createRoom(@PathVariable String roomId) {
        return "Room " + roomId + " created";
    }
}
