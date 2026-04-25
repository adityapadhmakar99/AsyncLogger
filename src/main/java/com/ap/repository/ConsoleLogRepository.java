package com.ap.repository;

import com.ap.model.Message;
import com.ap.enums.LogLevel;
import com.ap.utility.TimestampFormatter;

public class ConsoleLogRepository implements LogRepository {
    private LogLevel logLevel;
    private TimestampFormatter timestampFormatter;

    public ConsoleLogRepository(LogLevel logLevel, TimestampFormatter timestampFormatter) {
        this.logLevel = logLevel;
        this.timestampFormatter = timestampFormatter;
    }

    @Override
    public void write(Message message) {
        if (logLevel.shouldLog(message.getLevel())) {
            System.out.println(timestampFormatter.format(message));
        }
    }

    @Override
    public LogLevel getLogLevel() {
        return logLevel;
    }

    @Override
    public void setLogLevel(LogLevel level) {
        this.logLevel = level;
    }
}
