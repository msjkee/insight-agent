package com.msjkee.insight_agent.handler;

import com.msjkee.insight_agent.exception.JobNotReadyException;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(JobNotReadyException.class)
    public ResponseEntity<ErrorResponse> handleJobNotReadyException(JobNotReadyException ex) {
        return responseBuilder(
                HttpStatus.CONFLICT,
                ex.getMessage()
        );
    }

    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleEntityNotFoundException(EntityNotFoundException ex) {
        return responseBuilder(
                HttpStatus.NOT_FOUND,
                ex.getMessage()
        );
    }

    public ResponseEntity<ErrorResponse> responseBuilder(HttpStatus status, String message) {
        ErrorResponse response = ErrorResponse.builder().
                timestamp(LocalDateTime.now())
                .status(status.value())
                .error(status.getReasonPhrase())
                .message(message)
                .build();

        return new ResponseEntity<>(response, status);
    }
}
