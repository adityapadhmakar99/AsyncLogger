package com.ap.model;

import com.ap.enums.LogLevel;
import java.time.LocalDateTime;

public class Message {
    private final String content;
    private final LogLevel level;
    private final LocalDateTime timestamp;
    
    public Message(String content, LogLevel level) {
        this.content = content;
        this.level = level;
        this.timestamp = LocalDateTime.now();
    }
    
    public String getContent() {
        return content;
    }
    
    public LogLevel getLevel() {
        return level;
    }
    
    public LocalDateTime getTimestamp() {
        return timestamp;
    }
}
