package com.faraz.studentmanagementapi.service;

import com.faraz.studentmanagementapi.aop.annotation.TrackExecutionTime;
import com.faraz.studentmanagementapi.dto.request.CreateStudentRequestDTO;
import com.faraz.studentmanagementapi.dto.request.StudentProfileRequestDTO;
import com.faraz.studentmanagementapi.dto.request.UpdateStudentRequestDTO;
import com.faraz.studentmanagementapi.dto.response.*;
import com.faraz.studentmanagementapi.entity.Department;
import com.faraz.studentmanagementapi.entity.SportsClub;
import com.faraz.studentmanagementapi.entity.Student;
import com.faraz.studentmanagementapi.entity.StudentProfile;
import com.faraz.studentmanagementapi.exception.DuplicateResourceException;
import com.faraz.studentmanagementapi.exception.ResourceNotFoundException;
import com.faraz.studentmanagementapi.mapper.SportsClubMapper;
import com.faraz.studentmanagementapi.mapper.StudentProfileMapper;
import com.faraz.studentmanagementapi.repository.DepartmentRepository;
import com.faraz.studentmanagementapi.repository.SportsClubRepository;
import com.faraz.studentmanagementapi.repository.StudentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

@Service
public class StudentService {

    private final StudentRepository studentRepository;
    private final StudentProfileMapper studentProfileMapper;
    private final DepartmentRepository departmentRepository;
    private final SportsClubRepository sportsClubRepository;
    private final SportsClubMapper sportsClubMapper;

    public StudentService(
            StudentRepository studentRepository,
            StudentProfileMapper studentProfileMapper,
            DepartmentRepository departmentRepository,
            SportsClubRepository sportsClubRepository,
            SportsClubMapper sportsClubMapper
    ) {
        this.studentRepository = studentRepository;
        this.studentProfileMapper = studentProfileMapper;
        this.departmentRepository = departmentRepository;
        this.sportsClubRepository = sportsClubRepository;
        this.sportsClubMapper = sportsClubMapper;
    }

    // CREATE
    @TrackExecutionTime(operation = "CREATE_STUDENT")
    public CreateStudentResponseDTO createStudent(CreateStudentRequestDTO studentRequestDTO) {
        Student student = mapToEntity(studentRequestDTO);
        if(emailExists(student.getEmail())) {
            throw new DuplicateResourceException
                    ("Student with email " + student.getEmail() + " already exists");
        }
        Long departmentId = studentRequestDTO.getDepartmentId();
        Department department = departmentRepository.findById(departmentId).orElseThrow(
                () -> new ResourceNotFoundException("Department not found for department id: " + departmentId)
        );
        student.setDepartment(department);
        StudentProfile studentProfile = studentProfileMapper.mapToStudentProfile(studentRequestDTO.getStudentProfile());
        student.setStudentProfile(studentProfile);
        Student studentResp = studentRepository.save(student);
        return mapToCreateStudentResponseDTO(studentResp);
    }

    // GET
    @TrackExecutionTime(operation = "GET_STUDENT")
    public StudentResponseDTO getStudent(Long id) {
//        Optional<Student> studentResp = studentRepository.findByIdAndDeletedIsFalse(id);

//        if(studentResp.isPresent()) {
//            return mapToCreateStudentResponseDTO(studentResp.get());
//        }
//        return null;
//        return mapToCreateStudentResponseDTO(studentResp.get());

//        Student studentResp = studentRepository
//                .findByIdAndDeletedIsFalse(id)
//                .orElse(null);
//
//        return mapToCreateStudentResponseDTO(studentResp);

        Student studentResp = studentRepository
                .findByIdAndDeletedIsFalse(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException
                                ("Student with id " + id + " not found."));
        return mapToStudentResponseDTO(studentResp);
    }

    // GET ALL
    @TrackExecutionTime(operation = "GET_ALL_STUDENTS")
    public List<StudentResponseDTO> getAllStudents() {
        List<Student> studentList = studentRepository.findByDeletedIsFalse();
        return studentList.stream()
                .map(this::mapToStudentResponseDTO)
                .toList();
    }

    // UPDATE
    @TrackExecutionTime(operation = "UPDATE_STUDENT")
    public UpdateStudentResponseDTO updateStudent
    (Long id, UpdateStudentRequestDTO studentRequestDTO) {

        Student existingStudent = studentRepository
                .findByIdAndDeletedIsFalse(id)
                .orElseThrow(() -> new ResourceNotFoundException
                        ("Student with id " + id + " not found."));

        Long departmentId = studentRequestDTO.getDepartmentId();
        Department department = departmentRepository.findById(departmentId).orElseThrow(
                () -> new ResourceNotFoundException("Department not found for departmentId: " + departmentId)
        );

        existingStudent.setName(studentRequestDTO.getName());
        existingStudent.setAge(studentRequestDTO.getAge());
        existingStudent.setRollNo(studentRequestDTO.getRollNo());
        existingStudent.setDepartment(department);

        Student savedStudent = studentRepository.save(existingStudent);
        return mapToUpdateStudentResponseDTO(savedStudent);
    }

    // DELETE
    @TrackExecutionTime(operation = "DELETE_STUDENT")
    public void deleteStudent(Long id) {
        Student studentToDelete = studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException
                        ("Student with id " + id + " not found."));

        studentRepository.delete(studentToDelete);
    }

    // SOFT DELETE
    @TrackExecutionTime(operation = "SOFT_DELETE_STUDENT")
    public void deleteStudentSoftly(Long id) {
        Student studentToDelete = studentRepository
                .findByIdAndDeletedIsFalse(id)
                .orElseThrow(() -> new ResourceNotFoundException
                        ("Student with id " + id + " not found"));
        studentToDelete.setDeleted(true);
        studentToDelete.setUpdatedAt(LocalDateTime.now());
        studentRepository.save(studentToDelete);
    }

    // GET STUDENT PROFILE
    @TrackExecutionTime(operation = "GET_STUDENT_PROFILE")
    public StudentProfileResponseDTO getStudentProfile(Long studentId) {
        Student existingStudent = studentRepository.findById(studentId).orElseThrow(
                () -> new ResourceNotFoundException("Student for id: " + studentId + " not found")
        );
        StudentProfile studentProfile = existingStudent.getStudentProfile();
        if(studentProfile == null) {
            throw new ResourceNotFoundException("Profile for student with student_id " + studentId + " not found");
        }
        return studentProfileMapper.mapToStudentProfileResponseDTO(studentProfile);
    }


    // UPDATE STUDENT PROFILE
    @TrackExecutionTime(operation = "UPDATE_STUDENT_PROFILE")
    @Transactional
    public StudentProfileResponseDTO updateStudentProfile(StudentProfileRequestDTO studentProfileRequest, Long studentId) {
        Student existingStudent = studentRepository.findById(studentId).orElseThrow(
                () -> new ResourceNotFoundException("Student not found for id: " + studentId)
        );
        StudentProfile studentProfile = existingStudent.getStudentProfile();
        if(studentProfile == null) {
            throw new ResourceNotFoundException("Profile for student with student_id " + studentId + " not found");
        }
        studentProfile.setAddress(studentProfileRequest.getAddress());
        studentProfile.setBio(studentProfileRequest.getBio());
        studentProfile.setBloodGroup(studentProfileRequest.getBloodGroup());
        studentProfile.setCity(studentProfileRequest.getCity());
        studentProfile.setDateOfBirth(studentProfileRequest.getDateOfBirth());
        studentProfile.setGender(studentProfileRequest.getGender());
        studentProfile.setPhoneNumber(studentProfileRequest.getPhoneNumber());
        studentProfile.setState(studentProfileRequest.getState());
        return studentProfileMapper.mapToStudentProfileResponseDTO(studentProfile);
    }

    // Students joining sports club
    @TrackExecutionTime(operation = "JOIN_SPORT_CLUB")
    @Transactional
    public void joinSportsClub(Long studentId, Long sportsId) {
        Student student = studentRepository.findByIdAndDeletedIsFalse(studentId).orElseThrow(
                () -> new ResourceNotFoundException("Student not found for id: " + studentId)
        );
        SportsClub sportsClub = sportsClubRepository.findById(sportsId).orElseThrow(
                () -> new ResourceNotFoundException("Sports not found for id: " + sportsId)
        );
        for(SportsClub club : student.getSportsClubs()) {
            if(club.getId().equals(sportsClub.getId())) {
                throw new DuplicateResourceException("Student is already assigned to this club");
            }
        }
        student.getSportsClubs().add(sportsClub);
    }

    // REMOVING STUDENT FROM SPORT CLUB
    @TrackExecutionTime(operation = "REMOVE_STUDENT_FROM_SPORT_CLUB")
    @Transactional
    public void removeFromSportClub(Long studentId, Long sportClubId) {
        Student student = studentRepository.findByIdAndDeletedIsFalse(studentId).orElseThrow(
                () -> new ResourceNotFoundException("Student not found for id: " + studentId)
        );
        if(!sportsClubRepository.existsById(sportClubId)) {
            throw new ResourceNotFoundException("Sport club not found for id: " + sportClubId);
        }
        boolean isRemoved = false;
        Iterator<SportsClub> iterator = student.getSportsClubs().iterator();
        while (iterator.hasNext()) {
            SportsClub sportClub = iterator.next();
            if(Objects.equals(sportClub.getId(), sportClubId)) {
                iterator.remove();
                isRemoved = true;
                break;
            }
        }
        if(!isRemoved) {
            throw new ResourceNotFoundException("Student with id: " + studentId +
                    " is not associated with sport club with id: " + sportClubId);
        }
    }

    // SPORT CLUBS ASSOCIATED WITH STUDENT
    @TrackExecutionTime(operation = "SPORT CLUBS ASSOCIATED WITH STUDENT")
    @Transactional(readOnly = true)
    public List<SportsClubResponseDTO> sportsClubAssociatedWithStudent(Long studentId) {
        Student student = studentRepository.findByIdAndDeletedIsFalse(studentId).orElseThrow(
                () -> new ResourceNotFoundException("Student not found for id: " + studentId)
        );
        List<SportsClubResponseDTO> responseList = new ArrayList<>();
        for(SportsClub sportClub : student.getSportsClubs()) {
            responseList.add(sportsClubMapper.mapToSportsClubResponseDTO(sportClub));
        }
        return responseList;
    }


    // MAPPING METHODS
    private Student mapToEntity
    (CreateStudentRequestDTO studentRequestDTO) {

        Student student = new Student();
        student.setName(studentRequestDTO.getName());
        student.setAge(studentRequestDTO.getAge());
        student.setEmail(studentRequestDTO.getEmail());
        student.setRollNo(studentRequestDTO.getRollNo());
        student.setDeleted(false);
        return student;
    }

    private CreateStudentResponseDTO mapToCreateStudentResponseDTO(Student student) {
        CreateStudentResponseDTO responseDTO = new CreateStudentResponseDTO();
        responseDTO.setId(student.getId());
        responseDTO.setName(student.getName());
        responseDTO.setAge(student.getAge());
        responseDTO.setEmail(student.getEmail());
        responseDTO.setRollNo(student.getRollNo());
        responseDTO.setCreatedAt(student.getCreatedAt());
        responseDTO.setUpdatedAt(student.getUpdatedAt());
        StudentProfileResponseDTO studentProfileResponse = studentProfileMapper
                .mapToStudentProfileResponseDTO(student.getStudentProfile());
        responseDTO.setStudentProfile(studentProfileResponse);
        responseDTO.setDepartmentId(student.getDepartment().getId());
        return responseDTO;
    }

    private StudentResponseDTO mapToStudentResponseDTO(Student student) {
        StudentResponseDTO responseDTO = new StudentResponseDTO();
        responseDTO.setId(student.getId());
        responseDTO.setName(student.getName());
        responseDTO.setAge(student.getAge());
        responseDTO.setEmail(student.getEmail());
        responseDTO.setRollNo(student.getRollNo());
        responseDTO.setCreatedAt(student.getCreatedAt());
        responseDTO.setUpdatedAt(student.getUpdatedAt());
        StudentProfileResponseDTO studentProfileResponse
                = studentProfileMapper.mapToStudentProfileResponseDTO(student.getStudentProfile());
        responseDTO.setStudentProfile(studentProfileResponse);
        return responseDTO;
    }

    private UpdateStudentResponseDTO mapToUpdateStudentResponseDTO
            (Student student) {

        UpdateStudentResponseDTO responseDTO =
                new UpdateStudentResponseDTO();
        responseDTO.setId(student.getId());
        responseDTO.setName(student.getName());
        responseDTO.setAge(student.getAge());
        responseDTO.setEmail(student.getEmail());
        responseDTO.setRollNo(student.getRollNo());
        responseDTO.setUpdatedAt(student.getUpdatedAt());
        return responseDTO;
    }

    // Check methods
    private boolean emailExists(String email) {
        return studentRepository.existsByEmail(email);
    }
}
