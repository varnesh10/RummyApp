package com.rummy.app.WebSocketSessionManager;

import com.rummy.app.service.PlayerConnectionService;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.CloseStatus;
import org.springframework.web.socket.WebSocketSession;
import org.springframework.web.socket.handler.TextWebSocketHandler;

@Component
public class WebSocketSessionManager extends TextWebSocketHandler {

    private final PlayerConnectionService service;

    public WebSocketSessionManager(PlayerConnectionService service) {
        this.service = service;
    }

    @Override
    public void afterConnectionEstablished(WebSocketSession session) throws Exception {
        String query = session.getUri().getQuery();

        String roomId = null;
        String playerId = null;

        for (String param : query.split("&")) {
            if (param.startsWith("roomId=")) {
                roomId = param.split("=")[1];
            } else if (param.startsWith("playerId=")) {
                playerId = param.split("=")[1];
            }
        }

        service.connect(roomId, playerId);
    }

    @Override
    public void afterConnectionClosed(WebSocketSession session, CloseStatus status) throws Exception {
        String query = session.getUri().getQuery();

        String roomId = null;
        String playerId = null;

        for (String param : query.split("&")) {
            if (param.startsWith("roomId=")) {
                roomId = param.split("=")[1];
            } else if (param.startsWith("playerId=")) {
                playerId = param.split("=")[1];
            }
        }

        service.disconnect(roomId, playerId);
    }
}
