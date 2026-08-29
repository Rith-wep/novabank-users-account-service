package com.example.useraccount.dto;

import jakarta.persistence.Id;

public record ApiResponse<T>(
    int statusCode,
    String message,
    T data
) {
}
