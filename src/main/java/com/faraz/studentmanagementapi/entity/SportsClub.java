package com.faraz.studentmanagementapi.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "sports")
public class SportsClub {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(
            unique = true,
            nullable = false,
            length = 100
    )
    private String name;
    @Column(
            nullable = false,
            length = 100
    )
    private String sportsType;
    @Column(
            nullable = false,
            unique = true,
            length = 15
    )
    private String sportsCode;
    private String description;
    private String coachName;
    private boolean active = true;
}
