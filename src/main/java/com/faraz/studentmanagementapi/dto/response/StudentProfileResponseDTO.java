package com.faraz.studentmanagementapi.dto.response;

import com.faraz.studentmanagementapi.enums.BloodGroup;
import com.faraz.studentmanagementapi.enums.Gender;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class StudentProfileResponseDTO {
    private Long id;
    private LocalDate dateOfBirth;
    private Gender gender;
    private String phoneNumber;
    private String address;
    private String state;
    private String city;
    private BloodGroup bloodGroup;
    private String bio;
}
