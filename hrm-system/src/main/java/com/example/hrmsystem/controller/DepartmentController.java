package com.example.department.controller;

import com.example.department.dto.ApiResponse;
import com.example.department.dto.DepartmentDTO;
import com.example.department.entity.Department;
import com.example.department.service.DepartmentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/departments")
@RequiredArgsConstructor
public class DepartmentController {

    private final DepartmentService departmentService;

    @PostMapping
    public ResponseEntity<ApiResponse<Department>> createDepartment(@Valid @RequestBody DepartmentDTO departmentDTO) {
        Department savedDepartment = departmentService.createDepartment(departmentDTO);

        // Tạo response thành công
        ApiResponse<Department> response = new ApiResponse<>();
        response.setStatus("SUCCESS");
        response.setMessage("Tạo phòng ban thành công");
        response.setData(savedDepartment);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}