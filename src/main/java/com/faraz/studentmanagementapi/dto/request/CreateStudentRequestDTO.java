package com.faraz.studentmanagementapi.dto.request;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class CreateStudentRequestDTO {

    @NotBlank(message = "Name cannot be empty, null or blank")
    @Size(min = 2,
            max = 50,
            message = "Name size must in between 2-50 characters"
    )
    private String name;

    @NotNull(message = "Age is required")
    @Min(value = 18, message = "Student must be at least 18 years old")
    private Integer age;

    @NotBlank(message = "Email is required")
    @Email(message = "Student email must be valid")
    private String email;

    @NotNull(message = "Roll number is required")
    private Integer rollNo;

    @NotNull(message = "Profile should not be empty")
    @Valid
    private StudentProfileRequestDTO studentProfile;

    @NotNull(message = "Department id cannot be null and not be zero")
    @Positive(message = "Department id should be positive")
    private Long departmentId;
}
