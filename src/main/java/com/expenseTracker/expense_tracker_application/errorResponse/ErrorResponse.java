package com.expenseTracker.expense_tracker_application.errorResponse;

import lombok.Getter;
import org.springframework.http.HttpStatus;

import java.time.LocalDate;

public class ErrorResponse {

    @Getter
    LocalDate timestamp;
    HttpStatus status;
    @Getter
    String error;
    @Getter
    String Path;

    public ErrorResponse() {}

    public ErrorResponse(LocalDate timestamp, HttpStatus status, String error, String path) {
        this.timestamp = timestamp;
        this.status = status;
        this.error = error;
        this.Path = path;
    }

    public LocalDate getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDate timestamp) {
        this.timestamp = timestamp;
    }

    public HttpStatus getStatus() {
        return status;
    }

    public void setStatus(HttpStatus status) {
        this.status = status;
    }

    public String getError() {
        return error;
    }

    public void setError(String error) {
        this.error = error;
    }

    public String getPath() {
        return Path;
    }

    public void setPath(String path) {
        Path = path;
    }
}
