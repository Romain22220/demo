package com.romain.demo.exception;

import java.time.LocalDateTime;

public class ApiError {
    LocalDateTime timestamp;
    int status;
    String error;
    String message;
    String path;
}
