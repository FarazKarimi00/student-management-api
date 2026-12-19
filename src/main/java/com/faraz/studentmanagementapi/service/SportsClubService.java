package com.faraz.studentmanagementapi.service;

import com.faraz.studentmanagementapi.aop.annotation.TrackExecutionTime;
import com.faraz.studentmanagementapi.dto.request.SportsClubRequestDTO;
import com.faraz.studentmanagementapi.dto.response.SportsClubResponseDTO;
import com.faraz.studentmanagementapi.dto.response.StudentOverviewResponseDTO;
import com.faraz.studentmanagementapi.entity.SportsClub;
import com.faraz.studentmanagementapi.entity.Student;
import com.faraz.studentmanagementapi.exception.DuplicateResourceException;
import com.faraz.studentmanagementapi.exception.ResourceNotFoundException;
import com.faraz.studentmanagementapi.mapper.SportsClubMapper;
import com.faraz.studentmanagementapi.mapper.StudentMapper;
import com.faraz.studentmanagementapi.repository.SportsClubRepository;
import com.faraz.studentmanagementapi.repository.StudentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class SportsClubService {
    private final SportsClubRepository sportsClubRepository;
    private final SportsClubMapper sportsClubMapper;
    private final StudentRepository studentRepository;
    private final StudentMapper studentMapper;

    public SportsClubService(
            SportsClubRepository sportsClubRepository,
            SportsClubMapper sportsClubMapper,
            StudentRepository studentRepository,
            StudentMapper studentMapper
    ) {
        this.sportsClubRepository = sportsClubRepository;
        this.sportsClubMapper = sportsClubMapper;
        this.studentRepository = studentRepository;
        this.studentMapper = studentMapper;
    }

    // Create sports
    @TrackExecutionTime(operation = "CREATE SPORT CLUB")
    @Transactional
    public SportsClubResponseDTO createSport(SportsClubRequestDTO sportRequest) {
        String sportsCode = sportRequest.getSportsCode().trim().toUpperCase();
        if(sportsClubRepository.existsBySportsCode(sportsCode)) {
            throw new DuplicateResourceException("Sport with code: " + sportsCode + " is already present");
        }
        String sportName = sportRequest.getName().trim();
        if(sportsClubRepository.existsByName(sportName)) {
            throw new DuplicateResourceException("Sport with name: " + sportName + " is already present");
        }
        SportsClub sport = sportsClubMapper.mapToSportsClubEntity(sportRequest);
        sport.setSportsCode(sportsCode);
        sport.setName(sportName);
        SportsClub savedSport = sportsClubRepository.save(sport);
        return sportsClubMapper.mapToSportsClubResponseDTO(savedSport);
    }

    // Get sport by id
    @TrackExecutionTime(operation = "GET SPORT CLUB BY ID")
    public SportsClubResponseDTO getSportById(Long id) {
        SportsClub sport = sportsClubRepository.findById(id).orElseThrow(
                () ->new ResourceNotFoundException("Sport not found for id: " + id)
        );
        return sportsClubMapper.mapToSportsClubResponseDTO(sport);
    }

    // Get all sports
    @TrackExecutionTime(operation = "GET ALL SPORTS CLUB")
    public List<SportsClubResponseDTO> getAllSports() {
        List<SportsClub> sportList = sportsClubRepository.findAll();
        List<SportsClubResponseDTO> responseList = new ArrayList<>();
        for(SportsClub s: sportList) {
            responseList.add(sportsClubMapper.mapToSportsClubResponseDTO(s));
        }
        return responseList;
    }

    // Update Sport
    @TrackExecutionTime(operation = "UPDATE SPORT CLUB")
    @Transactional
    public SportsClubResponseDTO updateSport(Long id, SportsClubRequestDTO sportRequest) {
        SportsClub sport = sportsClubRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Sport not found for id: " + id)
        );
        String sportCode = sportRequest.getSportsCode().trim().toUpperCase();
        String sportName = sportRequest.getName().trim();
        if(sportsClubRepository.existsBySportsCodeAndIdNot(sportCode, id)) {
            throw new DuplicateResourceException("Sport with code : " + sportCode + " is already exists");
        }
        if(sportsClubRepository.existsByNameAndIdNot(sportName, id)) {
            throw new DuplicateResourceException("Sport with name: " + sportName + " is already exists");
        }
        sport.setName(sportName);
        sport.setSportsType(sportRequest.getSportsType());
        sport.setSportsCode(sportCode);
        sport.setDescription(sportRequest.getDescription());
        sport.setCoachName(sportRequest.getCoachName());
        return sportsClubMapper.mapToSportsClubResponseDTO(sport);
    }

    // Delete sport
    @TrackExecutionTime(operation = "DELETE SPORT CLUB")
    @Transactional
    public void deleteSport(Long id) {
        SportsClub sport = sportsClubRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Sport not found for id: " + id)
        );
        sportsClubRepository.delete(sport);
    }

    // Get all students via sport club id
    @TrackExecutionTime(operation = "GET ALL STUDENTS IN A SPORT CLUB")
    @Transactional(readOnly = true)
    public List<StudentOverviewResponseDTO> getAllStudents(Long sportClubId) {
        if(!sportsClubRepository.existsById(sportClubId)) {
            throw new ResourceNotFoundException("Sport club not found for id: " + sportClubId);
        }
        List<Student> studentList = studentRepository.findStudentsBySportsClubId(sportClubId);
        List<StudentOverviewResponseDTO> responseList = new ArrayList<>();
        for(Student student : studentList) {
            responseList.add(studentMapper.mapToStudentOverView(student));
        }
        return responseList;
    }

}
