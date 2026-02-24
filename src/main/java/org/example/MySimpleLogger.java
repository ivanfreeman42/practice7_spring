package org.example;

public class MySimpleLogger implements MyLogger {
    private String name;
    public MySimpleLogger(String name) {
        this.name = name;
    }
    @Override
    public void info(String message, Object... args) {
        System.out.println("INFO : " +  String.format(message, args));
    }

    @Override
    public void warn(String message, Object... args) {
        System.out.println("WARN : " +  String.format(message, args));
    }

    @Override
    public void error(String message, Object... args) {
        System.out.println("ERROR : " +  String.format(message, args));
    }
}
