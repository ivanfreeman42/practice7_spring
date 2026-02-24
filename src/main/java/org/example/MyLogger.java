package org.example;

public interface MyLogger {
    void info(String message, Object... args);
    void warn(String message, Object... args);
    void error(String message, Object... args);
}
