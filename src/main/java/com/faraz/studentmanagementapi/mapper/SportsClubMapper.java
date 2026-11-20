package com.faraz.studentmanagementapi.mapper;

import com.faraz.studentmanagementapi.dto.request.SportsClubRequestDTO;
import com.faraz.studentmanagementapi.dto.response.SportsClubResponseDTO;
import com.faraz.studentmanagementapi.entity.SportsClub;
import org.springframework.stereotype.Component;

@Component
public class SportsClubMapper {

    public SportsClub mapToSportsClubEntity(SportsClubRequestDTO sportRequest) {
        SportsClub sport = new SportsClub();
        sport.setName(sportRequest.getName());
        sport.setSportsType(sportRequest.getSportsType());
        sport.setSportsCode(sportRequest.getSportsCode());
        sport.setDescription(sportRequest.getDescription());
        sport.setCoachName(sportRequest.getCoachName());
        return sport;
    }

    public SportsClubResponseDTO mapToSportsClubResponseDTO(SportsClub sport) {
        SportsClubResponseDTO response = new SportsClubResponseDTO();
        response.setId(sport.getId());
        response.setName(sport.getName());
        response.setSportsType(sport.getSportsType());
        response.setSportsCode(sport.getSportsCode());
        response.setDescription(sport.getDescription());
        response.setCoachName(sport.getCoachName());
        response.setActive(sport.isActive());
        return response;
    }
}
