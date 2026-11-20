package com.faraz.studentmanagementapi.dto.response;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class SportsClubResponseDTO {
    private Long id;
    private String name;
    private String sportsType;
    private String sportsCode;
    private String description;
    private String coachName;
    private boolean active;
}
