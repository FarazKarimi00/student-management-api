package com.faraz.studentmanagementapi.repository;

import com.faraz.studentmanagementapi.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
    Optional<Student> findByIdAndDeletedIsFalse(Long id);
    List<Student> findByDeletedIsFalse();
    Boolean existsByEmail(String email);
    List<Student> findByDepartmentIdAndDeletedFalse(Long departmentId);

    @Query(
            """
                SELECT s FROM Student s
                JOIN s.sportsClubs sc
                WHERE sc.id = :sportClubId
                AND s.deleted = false
            """
    )
    List<Student> findStudentsBySportsClubId(@Param("sportClubId") Long sportClubId);
}
