package com.realtime.chat.chatsystem.kafka.producer;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.realtime.chat.chatsystem.dto.ChatMessage;

@Service
public class ChatMessageProducer {

    private static final String TOPIC = "chat-messages";

    private final KafkaTemplate<String, ChatMessage> kafkaTemplate;

    public ChatMessageProducer(KafkaTemplate<String, ChatMessage> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void send(ChatMessage message) {
        kafkaTemplate.send(TOPIC, message.getRoomId(), message);
    }
}
