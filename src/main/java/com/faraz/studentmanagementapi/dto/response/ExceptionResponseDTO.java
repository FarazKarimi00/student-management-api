package com.faraz.studentmanagementapi.dto.response;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
public class ExceptionResponseDTO {
    private LocalDateTime timeStamp;
    private boolean success;
    private int statusCode;
    private String error;
    private String message;
    private String path;


    public ExceptionResponseDTO
            (LocalDateTime timeStamp,
             boolean success,
             int statusCode,
             String error,
             String message,
             String path) {
        this.timeStamp = timeStamp;
        this.success = success;
        this.statusCode = statusCode;
        this.error = error;
        this.message = message;
        this.path = path;
    }
}