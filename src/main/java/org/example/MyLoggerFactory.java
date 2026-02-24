package org.example;

import java.util.concurrent.ConcurrentHashMap;
import java.util.Map;

public class MyLoggerFactory {
    private static final Map<String, MySimpleLogger> cache = new ConcurrentHashMap<>();

    public static MySimpleLogger getLogger(Class<?> clazz) {
        return cache.computeIfAbsent(
                clazz.getName(),
                name -> new MySimpleLogger(name)
        );
    }
}
