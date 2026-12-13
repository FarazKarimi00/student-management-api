package com.faraz.studentmanagementapi.dto.request;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class UpdateStudentRequestDTO {

    @NotBlank(message = "Name cannot be empty, blank or null")
    @Size(min = 2, max = 50, message = "Name size must in between 2-50 characters")
    private String name;

    @NotNull(message = "Age is required")
    @Min(value = 18, message = "Student must be at least 18 years old")
    private Integer age;

    @NotNull(message = "Roll number is required")
    private Integer rollNo;

    @NotNull(message = "Department id cannot be empty or null")
    @Positive
    private Long departmentId;
}
