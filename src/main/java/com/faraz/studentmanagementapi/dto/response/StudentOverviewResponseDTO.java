package com.faraz.studentmanagementapi.dto.response;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
public class StudentOverviewResponseDTO {
    private Long id;
    private String name;
    private Integer age;
    private String email;
    private Integer rollNo;
    private Long departmentId;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
