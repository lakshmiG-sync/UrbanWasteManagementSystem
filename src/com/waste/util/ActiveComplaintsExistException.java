package com.waste.util;
public class ActiveComplaintsExistException extends Exception {
    private String message;
    public ActiveComplaintsExistException(String message) {
        this.message = message;
    }
    @Override
    public String toString() {
        return message;
    }
}