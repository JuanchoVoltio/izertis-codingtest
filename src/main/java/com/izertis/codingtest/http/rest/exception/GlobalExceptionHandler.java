package com.izertis.codingtest.http.rest.exception;

import com.izertis.codingtest.application.util.exception.InvalidDataException;
import com.izertis.codingtest.http.dto.ErrorResponseDto;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(InvalidDataException.class)
    public ResponseEntity<ErrorResponseDto> handleInvalidData(InvalidDataException ex){
        return new ResponseEntity<>(
                ErrorResponseDto.builder()
                        .status(ErrorCodes.INVALID_DATA)
                        .message(ex.getMessage())
                        .timestamp(LocalDateTime.now())
                        .build(),
                HttpStatus.BAD_REQUEST);
    }

}
