package com.ap;

import com.ap.factory.LoggerFactory;
import com.ap.service.LoggingService;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== LOGGER LIBRARY DEMONSTRATION ===");

        testBasicLogging();
        testAsyncLogging();
        testThreads();
        testLogLevels();
        testConfigurationParsing();
        
        System.out.println("\n=== DEMONSTRATION COMPLETE ===");
    }
    
    private static void testBasicLogging() {
        System.out.println("=== 1. SYNCHRONOUS LOGGING TEST ===");
        System.out.println("Config: log_level:INFO logger_type:SYNC");
        System.out.println("Expected: Only INFO, WARN, ERROR, FATAL messages (DEBUG filtered out)");
        System.out.println("Behavior: Messages appear immediately (blocking)\n");
        
        String config = "log_level:INFO logger_type:SYNC sink_type:STDOUT";
        LoggingService logger = LoggerFactory.createLogger(config);
        
        System.out.println("Logging messages...");
        logger.debug("This DEBUG message will NOT appear (below INFO level)");
        logger.info("This INFO message WILL appear");
        logger.warn("This WARNING message WILL appear");
        logger.error("This ERROR message WILL appear");
        logger.fatal("This FATAL message WILL appear");
        
        logger.shutdown();
        System.out.println("✓ Sync test completed\n");
    }
    
    private static void testAsyncLogging() {
        System.out.println("=== 2. ASYNCHRONOUS LOGGING TEST ===");
        System.out.println("Config: log_level:DEBUG logger_type:ASYNC buffer_size:10");
        System.out.println("Expected: All messages appear (DEBUG level included)");
        System.out.println("Behavior: Messages queued and processed by background thread\n");
        
        String config = "log_level:DEBUG logger_type:ASYNC buffer_size:10 sink_type:STDOUT";
        LoggingService logger = LoggerFactory.createLogger(config);
        
        System.out.println("Logging messages (fast, non-blocking)...");
        logger.info("Async test starting");
        logger.debug("This DEBUG message WILL appear in async mode");
        logger.warn("Async warning message");
        logger.error("Async error message");
        
        System.out.println("All messages queued, shutting down async logger...");
        logger.shutdown();
        System.out.println("✓ Async test completed\n");
    }
    
    private static void testThreads() {
        System.out.println("=== 3. MULTI-THREADED LOGGING TEST ===");
        System.out.println("Config: log_level:INFO logger_type:ASYNC buffer_size:20");
        System.out.println("Expected: Messages from multiple threads appear in order");
        System.out.println("Behavior: Thread-safe concurrent logging with message ordering\n");
        
        String config = "log_level:INFO logger_type:ASYNC buffer_size:20 sink_type:STDOUT";
        LoggingService logger = LoggerFactory.createLogger(config);
        
        System.out.println("Starting 2 threads with different sleep times...");
        
        Thread t1 = new Thread(() -> {
            for (int i = 0; i < 3; i++) {
                logger.info("Thread-1: Processing step " + i);
                try {
                    Thread.sleep(50); // Slower thread
                } catch (InterruptedException e) {
                    break;
                }
            }
        });
        
        Thread t2 = new Thread(() -> {
            for (int i = 0; i < 3; i++) {
                logger.info("Thread-2: Processing step " + i);
                try {
                    Thread.sleep(30); // Faster thread
                } catch (InterruptedException e) {
                    break;
                }
            }
        });
        
        t1.start();
        t2.start();
        
        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {}
        
        System.out.println("Both threads completed, shutting down...");
        logger.shutdown();
        System.out.println("✓ Multi-threaded test completed\n");
    }
    
    private static void testLogLevels() {
        System.out.println("=== 4. LOG LEVEL FILTERING TEST ===");
        System.out.println("Config: log_level:ERROR logger_type:SYNC");
        System.out.println("Expected: Only ERROR and FATAL messages (DEBUG, INFO, WARN filtered out)");
        System.out.println("Behavior: Messages filtered based on priority (ERROR=4, FATAL=5)\n");
        
        String config = "log_level:ERROR logger_type:SYNC sink_type:STDOUT";
        LoggingService logger = LoggerFactory.createLogger(config);
        
        System.out.println("Testing different log levels...");
        logger.debug("DEBUG message - will NOT appear (priority 1 < 4)");
        logger.info("INFO message - will NOT appear (priority 2 < 4)");
        logger.warn("WARN message - will NOT appear (priority 3 < 4)");
        logger.error("ERROR message - WILL appear (priority 4 >= 4)");
        logger.fatal("FATAL message - WILL appear (priority 5 >= 4)");
        
        logger.shutdown();
        System.out.println("✓ Log level filtering test completed\n");
    }
    
    private static void testConfigurationParsing() {
        System.out.println("=== 5. CONFIGURATION PARSING TEST ===");
        System.out.println("Testing different configuration string formats");
        System.out.println("Format: key:value key:value key:value\n");
        
        // Test minimal config
        System.out.println("Testing minimal config...");
        String minimalConfig = "log_level:WARN logger_type:SYNC";
        LoggingService logger1 = LoggerFactory.createLogger(minimalConfig);
        logger1.info("This will appear (INFO >= WARN)");
        logger1.debug("This won't appear (DEBUG < WARN)");
        logger1.shutdown();
        
        // Test full config
        System.out.println("\nTesting full config with all options...");
        String fullConfig = "ts_format:dd-MM-yyyy-HH-mm-ss log_level:INFO logger_type:ASYNC buffer_size:5 sink_type:STDOUT";
        LoggingService logger2 = LoggerFactory.createLogger(fullConfig);
        logger2.info("Full config test - async with custom timestamp");
        logger2.shutdown();
        
        System.out.println("✓ Configuration parsing test completed\n");
    }
}