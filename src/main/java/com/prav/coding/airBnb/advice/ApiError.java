package com.prav.coding.airBnb.advice;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
@AllArgsConstructor
public class ApiError {

    private LocalDateTime timestamp;
    private HttpStatus statusCode;
    private String error;
    private List<String> subErrors;

    public ApiError() {
        this.timestamp = LocalDateTime.now();
    }

    public ApiError(HttpStatus statusCode, String error, List<String> subErrors) {
        this();
        this.statusCode = statusCode;
        this.error = error;
        this.subErrors = subErrors;
    }
}
