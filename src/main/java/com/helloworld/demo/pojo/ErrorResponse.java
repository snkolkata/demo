package com.helloworld.demo.pojo;

import java.time.LocalDateTime;

public class ErrorResponse {

    public String getTimestamp() {
        return timestamp;
    }

    public ErrorResponse(String message, String details) {
        this.timestamp = LocalDateTime.now().toString();
        this.message = message;
        this.details = details;
    }

    public void setTimestamp(String timestamp) {
        this.timestamp = timestamp;
    }

    private String timestamp;
    private String message;

    public String getDetails() {
        return details;
    }

    public void setDetails(String details) {
        this.details = details;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    private String details;
}
