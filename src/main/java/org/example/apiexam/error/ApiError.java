package org.example.apiexam.error;

public record ApiError(int status, String timestamp, String message) {
}
