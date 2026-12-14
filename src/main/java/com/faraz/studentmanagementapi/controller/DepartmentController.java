package com.faraz.studentmanagementapi.controller;

import com.faraz.studentmanagementapi.dto.request.DepartmentRequestDTO;
import com.faraz.studentmanagementapi.dto.response.ApiSuccessResponseDTO;
import com.faraz.studentmanagementapi.dto.response.DepartmentResponseDTO;
import com.faraz.studentmanagementapi.dto.response.StudentOverviewResponseDTO;
import com.faraz.studentmanagementapi.service.DepartmentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/departments")
public class DepartmentController {
    private final DepartmentService departmentService;
    public DepartmentController(DepartmentService departmentService) {
        this.departmentService = departmentService;
    }

    @PostMapping
    public ResponseEntity<ApiSuccessResponseDTO<DepartmentResponseDTO>> createDepartment
            (@Valid @RequestBody DepartmentRequestDTO departmentRequest) {
        DepartmentResponseDTO departmentResponse = departmentService.createDepartment(departmentRequest);
        ApiSuccessResponseDTO<DepartmentResponseDTO> response
                = new ApiSuccessResponseDTO<>(
                    LocalDateTime.now(),
                    true,
                    "Department created successfully",
                    departmentResponse
                );
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiSuccessResponseDTO<DepartmentResponseDTO>> getDepartment(@PathVariable Long id) {
        DepartmentResponseDTO departmentResponse = departmentService.getDepartmentById(id);
        ApiSuccessResponseDTO<DepartmentResponseDTO> response =
                new ApiSuccessResponseDTO<>(
                        LocalDateTime.now(),
                        true,
                        "Department fetched successfully",
                        departmentResponse
                );
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<ApiSuccessResponseDTO<List<DepartmentResponseDTO>>> getAllDepartments() {
        List<DepartmentResponseDTO> departmentList = departmentService.getAllDepartments();
        ApiSuccessResponseDTO<List<DepartmentResponseDTO>> response =
                new ApiSuccessResponseDTO<>(
                        LocalDateTime.now(),
                        true,
                        "All departments fetched",
                        departmentList
                );
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiSuccessResponseDTO<DepartmentResponseDTO>> updateDepartment
            (@PathVariable Long id, @Valid @RequestBody DepartmentRequestDTO departmentRequest) {
        DepartmentResponseDTO departmentResponse = departmentService.updateDepartment(departmentRequest, id);
        ApiSuccessResponseDTO<DepartmentResponseDTO> response =
                new ApiSuccessResponseDTO<>(
                        LocalDateTime.now(),
                        true,
                        "Department updated successfully",
                        departmentResponse
                );
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiSuccessResponseDTO<Void>> deleteDepartment(@PathVariable Long id) {
        departmentService.deleteDepartment(id);
        ApiSuccessResponseDTO<Void> response =
                new ApiSuccessResponseDTO<>(
                        LocalDateTime.now(),
                        true,
                        "Department deleted successfully",
                        null
                );
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{departmentId}/students")
    public ResponseEntity<ApiSuccessResponseDTO<List<StudentOverviewResponseDTO>>> getAllStudents(@PathVariable Long departmentId) {
        List<StudentOverviewResponseDTO> studentList = departmentService.getStudentsByDepartmentId(departmentId);
        ApiSuccessResponseDTO<List<StudentOverviewResponseDTO>> response = new ApiSuccessResponseDTO<>(
                LocalDateTime.now(),
                true,
                "Students fetched successfully",
                studentList
        );
        return ResponseEntity.ok(response);
    }
}
