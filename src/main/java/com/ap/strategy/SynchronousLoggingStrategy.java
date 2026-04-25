package com.ap.strategy;

import com.ap.enums.LogLevel;
import com.ap.model.Message;
import com.ap.repository.LogRepository;

public class SynchronousLoggingStrategy implements LoggingStrategy {
    private final LogRepository logRepository;
    private final Object lock = new Object();
    
    public SynchronousLoggingStrategy(LogRepository logRepository) {
        this.logRepository = logRepository;
    }
    
    @Override
    public void log(Message message) {
        synchronized (lock) {
            logRepository.write(message);
        }
    }
    
    @Override
    public void shutdown() {
        logRepository.setLogLevel(LogLevel.DEBUG);
    }
}
