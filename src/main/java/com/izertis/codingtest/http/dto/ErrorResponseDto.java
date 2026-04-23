package com.izertis.codingtest.http.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;

@AllArgsConstructor
@Getter
@Builder
public class ErrorResponseDto {
    int status;
    String message;
    LocalDateTime timestamp;
}
