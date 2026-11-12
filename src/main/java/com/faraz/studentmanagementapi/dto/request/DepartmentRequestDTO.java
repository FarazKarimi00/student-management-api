package com.faraz.studentmanagementapi.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class DepartmentRequestDTO {

    @NotBlank(message = "Department name cannot be empty, null or blank")
    @Size(
            min = 2,
            max = 100,
            message = "Department name size must be in between 2-100 characters"
    )
    private String name;

    @NotBlank(message = "Department code cannot be empty, null or blank")
    @Size(
            min = 2,
            max = 10,
            message = "Department code size must be in between 2-10 characters"
    )
    private String departmentCode;

    private String description;

    @NotBlank(message = "HOD name is required")
    private String hodName;
}
