package com.faraz.studentmanagementapi.dto.response;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class DepartmentResponseDTO {
    private Long id;
    private String name;
    private String departmentCode;
    private String description;
    private String hodName;
    private boolean active;
}
