package com.ap.config;

import com.ap.enums.LogLevel;
import com.ap.enums.LoggerType;
import com.ap.enums.SinkType;

public class LoggerConfig {
    private String loggerName;
    private String timestampFormat;
    private LogLevel logLevel;
    private LoggerType loggerType;
    private int bufferSize;
    private SinkType sinkType;

    public LoggerConfig(String loggerName, String timestampFormat, LogLevel logLevel, 
                        LoggerType loggerType, int bufferSize, SinkType sinkType) {
        this.loggerName = loggerName;
        this.timestampFormat = timestampFormat;
        this.logLevel = logLevel;
        this.loggerType = loggerType;
        this.bufferSize = bufferSize;
        this.sinkType = sinkType;
    }
    
    public String getLoggerName() {
        return loggerName;
    }
    
    public String getTimestampFormat() {
        return timestampFormat;
    }
    
    public LogLevel getLogLevel() {
        return logLevel;
    }
    
    public LoggerType getLoggerType() {
        return loggerType;
    }
    
    public int getBufferSize() {
        return bufferSize;
    }
    
    public SinkType getSinkType() {
        return sinkType;
    }
}
