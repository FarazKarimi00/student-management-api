package com.faraz.studentmanagementapi.controller;

import com.faraz.studentmanagementapi.dto.request.SportsClubRequestDTO;
import com.faraz.studentmanagementapi.dto.response.ApiSuccessResponseDTO;
import com.faraz.studentmanagementapi.dto.response.SportsClubResponseDTO;
import com.faraz.studentmanagementapi.dto.response.StudentOverviewResponseDTO;
import com.faraz.studentmanagementapi.service.SportsClubService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/sports-club")
public class SportsClubController {
    private final SportsClubService sportsClubService;
    public SportsClubController(SportsClubService sportsClubService) {
        this.sportsClubService = sportsClubService;
    }

    @PostMapping
    public ResponseEntity<ApiSuccessResponseDTO<SportsClubResponseDTO>> createSport(@Valid @RequestBody SportsClubRequestDTO sportRequest) {
        SportsClubResponseDTO sportResponseDTO = sportsClubService.createSport(sportRequest);
        ApiSuccessResponseDTO<SportsClubResponseDTO> response =
                new ApiSuccessResponseDTO<>(
                        LocalDateTime.now(),
                        true,
                        "Sport created successfully",
                        sportResponseDTO
                );
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiSuccessResponseDTO<SportsClubResponseDTO>> getSportById(@PathVariable Long id) {
        SportsClubResponseDTO sportResponseDTO = sportsClubService.getSportById(id);
        ApiSuccessResponseDTO<SportsClubResponseDTO> response =
                new ApiSuccessResponseDTO<>(
                        LocalDateTime.now(),
                        true,
                        "Sport fetched successfully",
                        sportResponseDTO
                );
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<ApiSuccessResponseDTO<List<SportsClubResponseDTO>>> getAllSports() {
        List<SportsClubResponseDTO> sportsList = sportsClubService.getAllSports();
        ApiSuccessResponseDTO<List<SportsClubResponseDTO>> response =
                new ApiSuccessResponseDTO<>(
                        LocalDateTime.now(),
                        true,
                        "Sports data retrieved successfully",
                        sportsList
                );
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiSuccessResponseDTO<SportsClubResponseDTO>> updateSport(@PathVariable Long id,
                                                                                    @Valid @RequestBody SportsClubRequestDTO sportRequest) {
        SportsClubResponseDTO sportResponse = sportsClubService.updateSport(id, sportRequest);
        ApiSuccessResponseDTO<SportsClubResponseDTO> response = new ApiSuccessResponseDTO<>(
                LocalDateTime.now(),
                true,
                "Sport updated successfully",
                sportResponse
        );
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSport(@PathVariable Long id) {
        sportsClubService.deleteSport(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{sportClubId}/students")
    public ResponseEntity<ApiSuccessResponseDTO<List<StudentOverviewResponseDTO>>> getAllStudents(@PathVariable Long sportClubId) {
        ApiSuccessResponseDTO<List<StudentOverviewResponseDTO>> response = new ApiSuccessResponseDTO<>(
                LocalDateTime.now(),
                true,
                "Students fetched successfully for sport club with id: " + sportClubId,
                sportsClubService.getAllStudents(sportClubId)
        );
        return ResponseEntity.ok(response);
    }
}
