package com.ap.repository;

import com.ap.model.Message;
import com.ap.enums.LogLevel;

public interface LogRepository {
    void write(Message message);
    LogLevel getLogLevel();
    void setLogLevel(LogLevel level);
}
