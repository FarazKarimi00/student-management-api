package com.faraz.studentmanagementapi.mapper;

import com.faraz.studentmanagementapi.dto.request.StudentProfileRequestDTO;
import com.faraz.studentmanagementapi.dto.response.StudentProfileResponseDTO;
import com.faraz.studentmanagementapi.entity.StudentProfile;
import org.springframework.stereotype.Component;

@Component
public class StudentProfileMapper {
    public StudentProfile mapToStudentProfile(StudentProfileRequestDTO studentProfileRequest) {
        StudentProfile studentProfile = new StudentProfile();
        studentProfile.setDateOfBirth(studentProfileRequest.getDateOfBirth());
        studentProfile.setGender(studentProfileRequest.getGender());
        studentProfile.setPhoneNumber(studentProfileRequest.getPhoneNumber());
        studentProfile.setAddress(studentProfileRequest.getAddress());
        studentProfile.setState(studentProfileRequest.getState());
        studentProfile.setCity(studentProfileRequest.getCity());
        studentProfile.setBloodGroup(studentProfileRequest.getBloodGroup());
        studentProfile.setBio(studentProfileRequest.getBio());
        return studentProfile;
    }

    public StudentProfileResponseDTO mapToStudentProfileResponseDTO(StudentProfile studentProfile) {
        StudentProfileResponseDTO studentProfileResponse = new StudentProfileResponseDTO();
        studentProfileResponse.setId(studentProfile.getId());
        studentProfileResponse.setDateOfBirth(studentProfile.getDateOfBirth());
        studentProfileResponse.setGender(studentProfile.getGender());
        studentProfileResponse.setPhoneNumber(studentProfile.getPhoneNumber());
        studentProfileResponse.setAddress(studentProfile.getAddress());
        studentProfileResponse.setState(studentProfile.getState());
        studentProfileResponse.setCity(studentProfile.getCity());
        studentProfileResponse.setBloodGroup(studentProfile.getBloodGroup());
        studentProfileResponse.setBio(studentProfile.getBio());
        return studentProfileResponse;
    }
}
