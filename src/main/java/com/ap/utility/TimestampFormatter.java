package com.ap.utility;

import com.ap.model.Message;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class TimestampFormatter {
    private final DateTimeFormatter formatter;
    
    public TimestampFormatter(String pattern) {
        this.formatter = DateTimeFormatter.ofPattern(pattern);
    }
    
    public String format(Message message) {
        return String.format("%s [%s] %s", 
            message.getTimestamp().format(formatter),
            message.getLevel().name(),
            message.getContent());
    }
}
