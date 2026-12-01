package com.faraz.studentmanagementapi.dto.request;

import com.faraz.studentmanagementapi.enums.BloodGroup;
import com.faraz.studentmanagementapi.enums.Gender;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
public class StudentProfileRequestDTO {
    @NotNull(message = "Date of birth should not be empty")
    @Past(message = "Date of birth must be in the past")
    private LocalDate dateOfBirth;

    @NotNull(message = "Gender field can't be empty")
    private Gender gender;

    @NotBlank(message = "Enter a valid phone number")
    @Size(min = 10, max = 10, message = "Phone number contains exactly 10 digits")
    @Pattern(regexp = "\\d{10}", message = "Phone number should contains exactly 10 digits")
    private String phoneNumber;

    @NotBlank(message = "Please provide address")
    private String address;

    @NotBlank(message = "Enter your state")
    private String state;

    @NotBlank(message = "Enter your city")
    private String city;

    @NotNull(message = "Enter your blood group")
    private BloodGroup bloodGroup;

    private String bio;
}
