package com.ap.config;

import com.ap.enums.LogLevel;
import com.ap.enums.LoggerType;
import com.ap.enums.SinkType;

public class ConfigParser {
    public static LoggerConfig parse(String configString) {
        String[] parts = configString.split(" ");
        
        String name = "default";
        String tsFormat = "dd-MM-yyyy-HH-mm-ss";
        LogLevel level = LogLevel.INFO;
        LoggerType type = LoggerType.SYNC;
        int bufferSize = 10;
        SinkType sinkType = SinkType.STDOUT;
        
        for (String part : parts) {
            String[] keyValue = part.split(":");
            if (keyValue.length == 2) {
                switch (keyValue[0]) {
                    case "ts_format":
                        tsFormat = keyValue[1];
                        break;
                    case "log_level":
                        level = LogLevel.valueOf(keyValue[1].toUpperCase());
                        break;
                    case "logger_type":
                        type = LoggerType.valueOf(keyValue[1].toUpperCase());
                        break;
                    case "buffer_size":
                        bufferSize = Integer.parseInt(keyValue[1]);
                        break;
                    case "sink_type":
                        sinkType = SinkType.valueOf(keyValue[1].toUpperCase());
                        break;
                }
            }
        }
        
        return new LoggerConfig(name, tsFormat, level, type, bufferSize, sinkType);
    }
}
