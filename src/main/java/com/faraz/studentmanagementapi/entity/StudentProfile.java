package com.faraz.studentmanagementapi.entity;

import com.faraz.studentmanagementapi.enums.BloodGroup;
import com.faraz.studentmanagementapi.enums.Gender;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "student_profiles")
public class StudentProfile {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate dateOfBirth;

    @Enumerated(EnumType.STRING)
    private Gender gender;

    private String phoneNumber;
    private String address;
    private String state;
    private String city;

    @Enumerated(EnumType.STRING)
    private BloodGroup bloodGroup;

    private String bio;
}
