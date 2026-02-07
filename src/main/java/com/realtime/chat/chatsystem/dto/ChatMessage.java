package com.realtime.chat.chatsystem.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * ChatMessage DTO.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ChatMessage {

    /**
     * Unique ID for the message
     */
    private String messageId;

    /**
     * Chat room / conversation identifier
     */
    private String roomId;

    /**
     * User who sent the message
     */
    private String senderId;

    /**
     * Actual message content
     */
    private String content;

    /**
     * time in milliseconds
     */
    private long timestamp;
}
