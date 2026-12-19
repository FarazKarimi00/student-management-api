package com.faraz.studentmanagementapi.mapper;

import com.faraz.studentmanagementapi.dto.response.StudentOverviewResponseDTO;
import com.faraz.studentmanagementapi.entity.Student;
import org.springframework.stereotype.Component;

@Component
public class StudentMapper {

    public StudentOverviewResponseDTO mapToStudentOverView(Student student) {
        StudentOverviewResponseDTO studentOverviewResp = new StudentOverviewResponseDTO();
        studentOverviewResp.setId(student.getId());
        studentOverviewResp.setName(student.getName());
        studentOverviewResp.setAge(student.getAge());
        studentOverviewResp.setEmail(student.getEmail());
        studentOverviewResp.setRollNo(student.getRollNo());
        studentOverviewResp.setCreatedAt(student.getCreatedAt());
        studentOverviewResp.setUpdatedAt(student.getUpdatedAt());
        return studentOverviewResp;
    }
}
