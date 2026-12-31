package org.koustav.payshield.dto;

import java.time.Instant;
import java.util.Map;

public class ValidationErrorResponse {
    private Map<String, String> errors;
    private int status;
    private String message;
    private Instant timestamp;

    public ValidationErrorResponse(Map<String, String> errors, int status, String message, Instant timestamp) {
        this.errors = errors;
        this.status = status;
        this.message = message;
        this.timestamp = timestamp;
    }

    public Map<String, String> getErrors() {
        return errors;
    }

    public void setErrors(Map<String, String> errors) {
        this.errors = errors;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public Instant getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(Instant timestamp) {
        this.timestamp = timestamp;
    }
}
