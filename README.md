# AsyncLogger - Flexible Java Logging Library

A lightweight, configurable Java logging library that supports both synchronous and asynchronous logging with multiple log levels and output sinks.

## Features

- **Dual Logging Modes**: Synchronous and asynchronous logging strategies
- **Configurable Log Levels**: DEBUG, INFO, WARN, ERROR, FATAL with priority-based filtering
- **Thread-Safe**: Supports concurrent logging from multiple threads
- **Flexible Configuration**: Simple string-based configuration parsing
- **Custom Timestamps**: Configurable timestamp formatting
- **Multiple Output Sinks**: Console output (extensible for file, database, etc.)
- **Buffered Async Logging**: Configurable buffer size for optimal performance

## Quick Start

### Basic Usage

```java
import com.ap.factory.LoggerFactory;
import com.ap.service.LoggingService;

// Create a synchronous logger
String config = "log_level:INFO logger_type:SYNC sink_type:STDOUT";
LoggingService logger = LoggerFactory.createLogger(config);

logger.info("Application started");
logger.error("An error occurred");
logger.shutdown();
```

### Asynchronous Logging

```java
// Create an asynchronous logger with buffering
String config = "log_level:DEBUG logger_type:ASYNC buffer_size:20 sink_type:STDOUT";
LoggingService asyncLogger = LoggerFactory.createLogger(config);

asyncLogger.debug("Debug message - will appear in async mode");
asyncLogger.info("Info message");
asyncLogger.shutdown(); // Important: flushes remaining messages
```

## Configuration Options

The library uses a simple key:value configuration string format:

| Parameter | Values | Default | Description |
|-----------|--------|---------|-------------|
| `log_level` | DEBUG, INFO, WARN, ERROR, FATAL | INFO | Minimum log level to output |
| `logger_type` | SYNC, ASYNC | SYNC | Synchronous or asynchronous logging |
| `buffer_size` | integer (1-1000) | 10 | Buffer size for async logging |
| `sink_type` | STDOUT, FILE, DATABASE | STDOUT | Output destination |
| `ts_format` | timestamp pattern | yyyy-MM-dd HH:mm:ss | Timestamp format |

### Configuration Examples

```java
// Minimal configuration
String minimal = "log_level:WARN logger_type:SYNC";

// Full configuration
String full = "ts_format:dd-MM-yyyy-HH-mm-ss log_level:INFO logger_type:ASYNC buffer_size:50 sink_type:STDOUT";

// Debug mode with async logging
String debug = "log_level:DEBUG logger_type:ASYNC buffer_size:100";
```

## Log Levels

Log levels are hierarchical with numeric priorities:

- **DEBUG (1)**: Detailed debugging information
- **INFO (2)**: General information messages
- **WARN (3)**: Warning messages for potentially harmful situations
- **ERROR (4)**: Error messages for serious issues
- **FATAL (5)**: Critical errors that may cause application termination

Only messages at or above the configured log level will be output.

## Architecture

The library follows a clean architecture pattern:

- **Service Layer**: `LoggingService` interface provides the public API
- **Strategy Pattern**: `LoggingStrategy` implementations for sync/async behavior
- **Factory Pattern**: `LoggerFactory` creates configured loggers
- **Repository Pattern**: `LogRepository` handles output destinations
- **Configuration**: `ConfigParser` and `LoggerConfig` manage settings

### Key Components

- `LoggingService`: Main interface with log methods (debug, info, warn, error, fatal)
- `SynchronousLoggingStrategy`: Immediate blocking log output
- `AsynchronousLoggingStrategy`: Non-blocking buffered logging with background thread
- `ConsoleLogRepository`: Console output implementation
- `ConfigParser`: Parses configuration strings into typed objects

## Multi-Threading Support

The library is designed to be thread-safe:

```java
String config = "log_level:INFO logger_type:ASYNC buffer_size:20";
LoggingService logger = LoggerFactory.createLogger(config);

// Multiple threads can log concurrently
Thread thread1 = new Thread(() -> {
    logger.info("Thread 1 message");
});

Thread thread2 = new Thread(() -> {
    logger.info("Thread 2 message");
});

thread1.start();
thread2.start();
thread1.join();
thread2.join();

logger.shutdown();
```

## Building and Running

### Prerequisites

- Java 21 or higher
- Maven 3.6 or higher

### Build

```bash
mvn clean compile
```

### Run Demo

```bash
mvn exec:java -Dexec.mainClass="com.ap.Main"
```

The demo includes:
1. Synchronous logging test
2. Asynchronous logging test
3. Multi-threaded logging test
4. Log level filtering test
5. Configuration parsing test

## Performance Considerations

- **Synchronous**: Lower throughput but immediate output, suitable for critical applications
- **Asynchronous**: Higher throughput with buffering, ideal for high-volume logging
- **Buffer Size**: Larger buffers improve async performance but increase memory usage
- **Log Level Filtering**: Efficient filtering prevents unnecessary message processing

## Extending the Library

### Adding New Output Sinks

Implement the `LogRepository` interface:

```java
public class FileLogRepository implements LogRepository {
    // Implementation for file logging
}
```

### Adding Custom Log Levels

Extend the `LogLevel` enum with new priority levels.

### Custom Timestamp Formatting

The `TimestampFormatter` supports any Java date/time pattern.

## License

This project is open source. See the LICENSE file for details.

## Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Add tests for new functionality
5. Submit a pull request

## Support

For issues and questions, please use the project's issue tracker.
