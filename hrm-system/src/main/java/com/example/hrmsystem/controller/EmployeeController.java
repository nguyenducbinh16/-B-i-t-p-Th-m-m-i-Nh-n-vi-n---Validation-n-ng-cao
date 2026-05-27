package com.example.department.controller;

import com.example.department.dto.ApiResponse;
import com.example.department.dto.EmployeeCreateDTO;
import com.example.department.entity.Employee;
import com.example.department.service.EmployeeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/employees")
@RequiredArgsConstructor
public class EmployeeController {

    private final EmployeeService employeeService;

    @PostMapping
    public ResponseEntity<ApiResponse<Employee>> createEmployee(@Valid @RequestBody EmployeeCreateDTO employeeDTO) {
        Employee savedEmployee = employeeService.createEmployee(employeeDTO);

        ApiResponse<Employee> response = new ApiResponse<>();
        response.setStatus("SUCCESS");
        response.setMessage("Tạo nhân viên thành công");
        response.setData(savedEmployee);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}