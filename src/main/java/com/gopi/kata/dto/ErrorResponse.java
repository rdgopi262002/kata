package com.gopi.kata.dto;

import java.time.LocalDateTime;

public record ErrorResponse(

        LocalDateTime timestamp,
        status,
        String error,
        String message,
        String path

) {
}