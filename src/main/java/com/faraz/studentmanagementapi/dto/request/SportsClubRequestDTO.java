package com.faraz.studentmanagementapi.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class SportsClubRequestDTO {
    @NotBlank(message = "Sports name cannot be empty, null or blank")
    @Size(
            min = 2,
            max = 100,
            message = "Sports name size must be between 2-100 characters"
    )
    private String name;

    @NotBlank(message = "sportsType cannot be empty, blank or null")
    @Size(
            min = 2,
            max = 100,
            message = "sportsType size must be between 2-100 characters"
    )
    private String sportsType;

    @NotBlank(message = "sport code cannot be empty, blank or null")
    @Size(
            min = 2,
            max = 15,
            message = "sport code size must be between 2-15 characters(prefer capital letters)"
    )
    private String sportsCode;

    private String description;
    private String coachName;
}
