package com.faraz.studentmanagementapi.service;

import com.faraz.studentmanagementapi.aop.annotation.TrackExecutionTime;
import com.faraz.studentmanagementapi.dto.request.DepartmentRequestDTO;
import com.faraz.studentmanagementapi.dto.response.DepartmentResponseDTO;
import com.faraz.studentmanagementapi.entity.Department;
import com.faraz.studentmanagementapi.exception.DuplicateResourceException;
import com.faraz.studentmanagementapi.exception.ResourceNotFoundException;
import com.faraz.studentmanagementapi.repository.DepartmentRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class DepartmentService {
    private final DepartmentRepository departmentRepository;
    public DepartmentService(DepartmentRepository departmentRepository) {
        this.departmentRepository = departmentRepository;
    }

    // CREATE DEPARTMENT
    @TrackExecutionTime(operation = "CREATE_DEPARTMENT")
    public DepartmentResponseDTO createDepartment(DepartmentRequestDTO departmentReq) {
        String code = departmentReq.getDepartmentCode().trim().toUpperCase();
        Department department = mapToDepartment(departmentReq);
        department.setDepartmentCode(code);
        if(departmentExists(departmentReq.getDepartmentCode())) {
            throw new DuplicateResourceException
                    ("Department with code " + departmentReq.getDepartmentCode() + " already exists");
        }
        Department departmentResponse = departmentRepository.save(department);
        return mapToDepartmentResponseDTO(departmentResponse);
    }

    // GET DEPARTMENT BY ID
    @TrackExecutionTime(operation = "GET_DEPARTMENT")
    public DepartmentResponseDTO getDepartmentById(Long id) {
        Department department = departmentRepository
                .findById(id)
                .orElseThrow(() -> new ResourceNotFoundException
                        ("Department with id: " + id + " not found"));
        return mapToDepartmentResponseDTO(department);
    }

    // GET ALL DEPARTMENTS
    @TrackExecutionTime(operation = "GET_ALL_DEPARTMENTS")
    public List<DepartmentResponseDTO> getAllDepartments() {
        List<Department> departmentList = departmentRepository.findAll();
        List<DepartmentResponseDTO> responseList = new ArrayList<>();
        for(Department department : departmentList) {
            responseList.add(mapToDepartmentResponseDTO(department));
        }
        return responseList;
    }

    // UPDATE DEPARTMENT
    @TrackExecutionTime(operation = "UPDATE_DEPARTMENT")
    public DepartmentResponseDTO updateDepartment(DepartmentRequestDTO request, Long id) {
        String code = request.getDepartmentCode().trim().toUpperCase();
        Department department = departmentRepository
                .findById(id)
                .orElseThrow(() -> new ResourceNotFoundException
                        ("Department not found for id: " + id));
        if(departmentRepository.existsByDepartmentCodeAndIdNot(code, id)) {
            throw new DuplicateResourceException("Department already exists with code: " + request.getDepartmentCode());
        }
        department.setName(request.getName());
        department.setDepartmentCode(code);
        department.setDescription(request.getDescription());
        department.setHodName(request.getHodName());
        Department updatedDepartment = departmentRepository.save(department);
        return mapToDepartmentResponseDTO(updatedDepartment);
    }

    // DELETE DEPARTMENT BY ID
    @TrackExecutionTime(operation = "DELETE_DEPARTMENT")
    public void deleteDepartment(Long id) {
        Department departmentToDelete = departmentRepository
                .findById(id)
                .orElseThrow(() -> new ResourceNotFoundException
                        ("Department not found for id: " + id));
        departmentRepository.delete(departmentToDelete);
    }

    // MAPPING METHODS
    private Department mapToDepartment(DepartmentRequestDTO request) {
        Department department = new Department();
        department.setName(request.getName());
        department.setDepartmentCode(request.getDepartmentCode());
        department.setDescription(request.getDescription());
        department.setHodName(request.getHodName());
        return department;
    }
    private DepartmentResponseDTO mapToDepartmentResponseDTO(Department department) {
        DepartmentResponseDTO response = new DepartmentResponseDTO();
        response.setId(department.getId());
        response.setName(department.getName());
        response.setDepartmentCode(department.getDepartmentCode());
        response.setDescription(department.getDescription());
        response.setHodName(department.getHodName());
        response.setActive(department.isActive());
        return response;
    }

    // Check methods
    private boolean departmentExists(String departmentCode) {
        return departmentRepository.existsByDepartmentCode(departmentCode);
    }
}

