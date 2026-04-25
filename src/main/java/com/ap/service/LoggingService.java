package com.ap.service;

import com.ap.enums.LogLevel;

public interface LoggingService {
    void log(String content, LogLevel level);
    void debug(String content);
    void info(String content);
    void warn(String content);
    void error(String content);
    void fatal(String content);
    void shutdown();
}
