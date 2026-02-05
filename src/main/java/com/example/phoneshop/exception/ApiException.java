package com.example.phoneshop.exception;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;


@Data
public class ApiException extends RuntimeException {

    private final HttpStatus status;
    private final String message;
}
