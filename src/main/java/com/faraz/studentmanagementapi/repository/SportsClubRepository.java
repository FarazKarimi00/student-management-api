package com.faraz.studentmanagementapi.repository;

import com.faraz.studentmanagementapi.entity.SportsClub;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SportsClubRepository extends JpaRepository<SportsClub, Long> {
    boolean existsBySportsCode(String code);
    boolean existsByName(String name);
    boolean existsBySportsCodeAndIdNot(String code, Long id);
    boolean existsByNameAndIdNot(String name, Long id);
}
