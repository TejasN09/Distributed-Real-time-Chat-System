package com.realtime.chat.websocket.handler;

import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.stereotype.Controller;

import com.realtime.chat.chatsystem.dto.ChatMessage;
import com.realtime.chat.chatsystem.kafka.producer.ChatMessageProducer;

@Controller
public class ChatWebSocketController {

    private final ChatMessageProducer producer;

    public ChatWebSocketController(ChatMessageProducer producer) {
        this.producer = producer;
    }

    @MessageMapping("/chat.send")
    public void sendMessage(ChatMessage message) {
        producer.send(message);
    }
}
