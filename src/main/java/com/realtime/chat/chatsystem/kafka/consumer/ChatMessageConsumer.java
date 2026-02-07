package com.realtime.chat.chatsystem.kafka.consumer;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

import com.realtime.chat.chatsystem.dto.ChatMessage;

@Service
public class ChatMessageConsumer {

    private final SimpMessagingTemplate messagingTemplate;

    public ChatMessageConsumer(SimpMessagingTemplate messagingTemplate) {
        this.messagingTemplate = messagingTemplate;
    }

    @KafkaListener(
            topics = "chat-messages",
            containerFactory = "kafkaListenerContainerFactory"
    )
    public void consume(ChatMessage message) {

        messagingTemplate.convertAndSend(
                "/topic/chat/" + message.getRoomId(),
                message
        );
    }
}
