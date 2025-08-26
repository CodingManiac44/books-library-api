package com.example.library.service;
public class ForbiddenException extends RuntimeException {
    public ForbiddenException(String message) { super(message); }
}
