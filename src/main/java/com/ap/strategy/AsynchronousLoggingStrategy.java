package com.ap.strategy;

import com.ap.model.Message;
import com.ap.repository.LogRepository;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

public class AsynchronousLoggingStrategy implements LoggingStrategy {
    private final LogRepository logRepository;
    private final BlockingQueue<Message> messageQueue;
    private final ExecutorService executor;
    private final AtomicBoolean isRunning;
    
    public AsynchronousLoggingStrategy(LogRepository logRepository, int bufferSize) {
        this.logRepository = logRepository;
        this.messageQueue = new LinkedBlockingQueue<>(bufferSize);
        this.executor = Executors.newSingleThreadExecutor();
        this.isRunning = new AtomicBoolean(true);
        
        startConsumer();
    }
    
    private void startConsumer() {
        executor.submit(() -> {
            while (isRunning.get() || !messageQueue.isEmpty()) {
                try {
                    Message message = messageQueue.take();
                    logRepository.write(message);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    break;
                }
            }
        });
    }
    
    @Override
    public void log(Message message) {
        try {
            messageQueue.put(message);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
    
    @Override
    public void shutdown() {
        isRunning.set(false);
        executor.shutdown();
        try {
            if (!executor.awaitTermination(5, TimeUnit.SECONDS)) {
                executor.shutdownNow();
            }
        } catch (InterruptedException e) {
            executor.shutdownNow();
            Thread.currentThread().interrupt();
        }
        logRepository.setLogLevel(logRepository.getLogLevel());
    }
}
