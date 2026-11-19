package com.faraz.studentmanagementapi.dto.response;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.Map;

@Getter
@Setter
@NoArgsConstructor
public class ValidationExceptionResponseDTO {
    private LocalDateTime timeStamp;
    private boolean success;
    private int statusCode;
    private String error;
    private String message;
    private String path;
    private Map<String, String> fieldErrors;

    public ValidationExceptionResponseDTO(
            LocalDateTime timeStamp,
            boolean success,
            int statusCode,
            String error,
            String message,
            String path,
            Map<String, String> fieldErrors) {
        this.timeStamp = timeStamp;
        this.success = success;
        this.statusCode = statusCode;
        this.error = error;
        this.message = message;
        this.path = path;
        this.fieldErrors = fieldErrors;
    }
}
