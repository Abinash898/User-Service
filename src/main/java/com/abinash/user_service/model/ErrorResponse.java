package com.abinash.user_service.model;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record ErrorResponse(LocalDateTime timestamp,int status, String errorMessage,String message,String path) {
}
