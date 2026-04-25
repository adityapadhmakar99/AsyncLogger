package com.ap.factory;

import com.ap.config.ConfigParser;
import com.ap.config.LoggerConfig;
import com.ap.enums.LoggerType;
import com.ap.repository.ConsoleLogRepository;
import com.ap.repository.LogRepository;
import com.ap.service.LoggingService;
import com.ap.service.LoggingServiceImpl;
import com.ap.strategy.AsynchronousLoggingStrategy;
import com.ap.strategy.LoggingStrategy;
import com.ap.strategy.SynchronousLoggingStrategy;
import com.ap.utility.TimestampFormatter;

public class LoggerFactory {
    public static LoggingService createLogger(LoggerConfig config) {
        TimestampFormatter formatter = new TimestampFormatter(config.getTimestampFormat());
        LogRepository repo = new ConsoleLogRepository(config.getLogLevel(), formatter);
        
        LoggingStrategy strategy;
        if (config.getLoggerType() == LoggerType.SYNC) {
            strategy = new SynchronousLoggingStrategy(repo);
        } else {
            strategy = new AsynchronousLoggingStrategy(repo, config.getBufferSize());
        }
        
        return new LoggingServiceImpl(strategy, config.getLogLevel());
    }
    
    public static LoggingService createLogger(String configString) {
        LoggerConfig config = ConfigParser.parse(configString);
        return createLogger(config);
    }
}
