
package com.springboot.service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

@Service
public class EventLogger {

    private final Path logFile = Path.of("logs", "experiment.csv");

    public synchronized void log(
            String userId,
            String variant,
            String event) {

        try {
            Files.createDirectories(logFile.getParent());

            boolean newFile = !Files.exists(logFile);

            String line = LocalDateTime.now()
                    + "," + userId
                    + "," + variant
                    + "," + event
                    + System.lineSeparator();

            if (newFile) {
                Files.writeString(
                    logFile,
                    "timestamp,userId,variant,event"
                        + System.lineSeparator(),
                    StandardOpenOption.CREATE
                );
            }

            Files.writeString(
                logFile,
                line,
                StandardOpenOption.CREATE,
                StandardOpenOption.APPEND
            );

        } catch (IOException e) {
            throw new RuntimeException(
                "실험 로그 저장 실패", e
            );
        }
    }
}
