package com.faraz.studentmanagementapi.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
public class ApiSuccessResponseDTO<T> {

    private LocalDateTime timestamp;
    private boolean success;
    private String message;
    private T data;

    public ApiSuccessResponseDTO(LocalDateTime timestamp,
                                 boolean success,
                                 String message,
                                 T data) {
        this.timestamp = timestamp;
        this.success = success;
        this.message = message;
        this.data = data;
    }
}
