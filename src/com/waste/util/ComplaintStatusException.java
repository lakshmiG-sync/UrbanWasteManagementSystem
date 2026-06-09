package com.waste.util;

public class ComplaintStatusException extends Exception {
    private String message;
    public ComplaintStatusException(String message) {
        this.message = message;
    }
    @Override
    public String toString() {
        return message;
    }
}