package com.ap.service;

import com.ap.enums.LogLevel;
import com.ap.model.Message;
import com.ap.strategy.LoggingStrategy;

public class LoggingServiceImpl implements LoggingService {
    private final LoggingStrategy loggingStrategy;
    private final LogLevel minLogLevel;

    public LoggingServiceImpl(LoggingStrategy loggingStrategy, LogLevel minLogLevel) {
        this.loggingStrategy = loggingStrategy;
        this.minLogLevel = minLogLevel;
    }

    @Override
    public void log(String content, LogLevel level) {
        if (minLogLevel.shouldLog(level)) {
            Message message = new Message(content, level);
            loggingStrategy.log(message);
        }
    }

    @Override
    public void debug(String content) {
        log(content, LogLevel.DEBUG);
    }

    @Override
    public void info(String content) {
        log(content, LogLevel.INFO);
    }

    @Override
    public void warn(String content) {
        log(content, LogLevel.WARN);
    }

    @Override
    public void error(String content) {
        log(content, LogLevel.ERROR);
    }

    @Override
    public void fatal(String content) {
        log(content, LogLevel.FATAL);
    }

    @Override
    public void shutdown() {
        loggingStrategy.shutdown();
    }
}
