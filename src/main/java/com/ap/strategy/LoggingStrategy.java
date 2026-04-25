package com.ap.strategy;

import com.ap.model.Message;

public interface LoggingStrategy {
    void log(Message message);
    void shutdown();
}
