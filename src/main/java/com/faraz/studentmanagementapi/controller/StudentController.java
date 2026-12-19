package com.faraz.studentmanagementapi.controller;

import com.faraz.studentmanagementapi.dto.request.CreateStudentRequestDTO;
import com.faraz.studentmanagementapi.dto.request.StudentProfileRequestDTO;
import com.faraz.studentmanagementapi.dto.request.UpdateStudentRequestDTO;
import com.faraz.studentmanagementapi.dto.response.*;
import com.faraz.studentmanagementapi.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    // CREATE
    @PostMapping
    public ResponseEntity<ApiSuccessResponseDTO<CreateStudentResponseDTO>> create
    (@Valid @RequestBody CreateStudentRequestDTO studentRequestDTO) {

        CreateStudentResponseDTO studentResponseDTO =
                studentService.createStudent(studentRequestDTO);

        ApiSuccessResponseDTO<CreateStudentResponseDTO> response =
                new ApiSuccessResponseDTO<>(
                        LocalDateTime.now(),
                        true,
                        "Student created Successfully",
                        studentResponseDTO
                );

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    // GET
    @GetMapping("/{id}")
    public ResponseEntity<ApiSuccessResponseDTO<StudentResponseDTO>> get
    (@PathVariable Long id) {

        StudentResponseDTO studentResp = studentService.getStudent(id);

        ApiSuccessResponseDTO<StudentResponseDTO> response =
                new ApiSuccessResponseDTO<>(
                        LocalDateTime.now(),
                        true,
                        "Student retrieved successfully",
                        studentResp
                );
        return ResponseEntity.ok(response);

    }

    // GET ALL
    @GetMapping
    public ResponseEntity<ApiSuccessResponseDTO<List<StudentResponseDTO>>> getAll() {
        List<StudentResponseDTO> studentList = studentService.getAllStudents();

        ApiSuccessResponseDTO<List<StudentResponseDTO>> response =
                new ApiSuccessResponseDTO<>(
                        LocalDateTime.now(),
                        true,
                        "Students retrieved successfully",
                        studentList
                );

        return ResponseEntity.ok(response);
    }

    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<ApiSuccessResponseDTO<UpdateStudentResponseDTO>> update
    (@PathVariable Long id, @Valid @RequestBody UpdateStudentRequestDTO studentRequestDTO) {

        UpdateStudentResponseDTO studentResp =
                studentService.updateStudent(id, studentRequestDTO);

        ApiSuccessResponseDTO<UpdateStudentResponseDTO> response =
                new ApiSuccessResponseDTO<>(
                        LocalDateTime.now(),
                        true,
                        "Student updated successfully",
                        studentResp
                );

        return ResponseEntity.ok(response);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        studentService.deleteStudent(id);
        return ResponseEntity.noContent().build();
    }

    // SOFT DELETE
    @PatchMapping("/delete-soft/{id}")
    public ResponseEntity<Void> softDelete(@PathVariable Long id) {
        studentService.deleteStudentSoftly(id);
        return ResponseEntity.noContent().build();
    }

    // GET STUDENT PROFILE
    @GetMapping("/{studentId}/profile")
    public ResponseEntity<ApiSuccessResponseDTO<StudentProfileResponseDTO>> getStudentProfile(@PathVariable Long studentId) {
        StudentProfileResponseDTO studentProfileResponse = studentService.getStudentProfile(studentId);
        ApiSuccessResponseDTO<StudentProfileResponseDTO> response = new ApiSuccessResponseDTO<>(
                LocalDateTime.now(),
                true,
                "Student Profile fetched successfully",
                studentProfileResponse
        );
        return ResponseEntity.ok(response);
    }

    // UPDATE STUDENT PROFILE
    @PutMapping("/{studentId}/profile")
    public ResponseEntity<ApiSuccessResponseDTO<StudentProfileResponseDTO>> updateStudentProfile
    (@Valid @RequestBody StudentProfileRequestDTO studentProfileRequest, @PathVariable Long studentId) {
        StudentProfileResponseDTO studentProfileResponse = studentService.updateStudentProfile(studentProfileRequest, studentId);
        ApiSuccessResponseDTO<StudentProfileResponseDTO> response = new ApiSuccessResponseDTO<>(
                LocalDateTime.now(),
                true,
                "Student Profile updated successfully",
                studentProfileResponse
        );
        return ResponseEntity.ok(response);
    }

    // STUDENT JOINING SPORTS CLUB
    @PostMapping("/{studentId}/join-sport-club/{sportId}")
    public ResponseEntity<Void> joinSportsClub(@PathVariable Long studentId, @PathVariable Long sportId) {
        studentService.joinSportsClub(studentId, sportId);
        return ResponseEntity.noContent().build();
    }

    // STUDENT LEAVING SPORT CLUB
    @DeleteMapping("/{studentId}/remove-sport-club/{sportClubId}")
    public ResponseEntity<Void> leaveSportClub(@PathVariable Long studentId, @PathVariable Long sportClubId) {
        studentService.removeFromSportClub(studentId, sportClubId);
        return ResponseEntity.noContent().build();
    }

    //SPORT CLUBS ASSOCIATED WITH STUDENT
    @GetMapping("/{studentId}/sports-clubs")
    public ResponseEntity<ApiSuccessResponseDTO<List<SportsClubResponseDTO>>> sportsClubsAssociatedWithStudent(@PathVariable Long studentId) {
        List<SportsClubResponseDTO> list = studentService.sportsClubAssociatedWithStudent(studentId);
        ApiSuccessResponseDTO<List<SportsClubResponseDTO>> response = new ApiSuccessResponseDTO<>(
                LocalDateTime.now(),
                true,
                "Sports clubs associated with student fetched successfully",
                list
        );
        return ResponseEntity.ok(response);
    }
}


