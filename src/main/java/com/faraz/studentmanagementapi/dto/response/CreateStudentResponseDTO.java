package com.faraz.studentmanagementapi.dto.response;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
public class CreateStudentResponseDTO {
    private Long id;
    private String name;
    private int age;
    private String email;
    private int rollNo;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private StudentProfileResponseDTO studentProfile;
    private Long departmentId;
}
