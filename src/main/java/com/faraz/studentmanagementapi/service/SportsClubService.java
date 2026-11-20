package com.faraz.studentmanagementapi.service;

import com.faraz.studentmanagementapi.dto.request.SportsClubRequestDTO;
import com.faraz.studentmanagementapi.dto.response.SportsClubResponseDTO;
import com.faraz.studentmanagementapi.entity.SportsClub;
import com.faraz.studentmanagementapi.exception.DuplicateResourceException;
import com.faraz.studentmanagementapi.exception.ResourceNotFoundException;
import com.faraz.studentmanagementapi.mapper.SportsClubMapper;
import com.faraz.studentmanagementapi.repository.SportsClubRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class SportsClubService {
    private final SportsClubRepository sportsClubRepository;
    private final SportsClubMapper sportsClubMapper;

    public SportsClubService(
            SportsClubRepository sportsClubRepository,
            SportsClubMapper sportsClubMapper
    ) {
        this.sportsClubRepository = sportsClubRepository;
        this.sportsClubMapper = sportsClubMapper;
    }

    // Create sports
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
    public SportsClubResponseDTO getSportById(Long id) {
        SportsClub sport = sportsClubRepository.findById(id).orElseThrow(
                () ->new ResourceNotFoundException("Sport not found for id: " + id)
        );
        return sportsClubMapper.mapToSportsClubResponseDTO(sport);
    }

    // Get all sports
    public List<SportsClubResponseDTO> getAllSports() {
        List<SportsClub> sportList = sportsClubRepository.findAll();
        List<SportsClubResponseDTO> responseList = new ArrayList<>();
        for(SportsClub s: sportList) {
            responseList.add(sportsClubMapper.mapToSportsClubResponseDTO(s));
        }
        return responseList;
    }

    // Update Sport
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
    @Transactional
    public void deleteSport(Long id) {
        SportsClub sport = sportsClubRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Sport not found for id: " + id)
        );
        sportsClubRepository.delete(sport);
    }
}
