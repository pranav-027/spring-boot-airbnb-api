package com.prav.coding.airBnb.advice;

import com.prav.coding.airBnb.exception.ResourceNotFoundException;
import com.prav.coding.airBnb.factory.RestResponseFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {


    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ApiError> handleResourceNotFoundException(ResourceNotFoundException ex) {
        ApiError error = ApiError.builder()
                .timestamp(LocalDateTime.now())
                .error(ex.getMessage())
                .statusCode(HttpStatus.NOT_FOUND)
                .build();

        return RestResponseFactory.buildNotFoundResponse(error);
    }

}
