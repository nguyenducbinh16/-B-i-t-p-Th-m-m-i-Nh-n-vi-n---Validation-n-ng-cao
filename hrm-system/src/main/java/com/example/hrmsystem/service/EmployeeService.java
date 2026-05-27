package com.example.department.service;

import com.example.department.dto.EmployeeCreateDTO;
import com.example.department.entity.Department;
import com.example.department.entity.Employee;
import com.example.department.exception.ResourceNotFoundException;
import com.example.department.repository.DepartmentRepository;
import com.example.department.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final DepartmentRepository departmentRepository;

    @Transactional
    public Employee createEmployee(EmployeeCreateDTO employeeDTO) {
        // Kiểm tra email đã tồn tại chưa
        if (employeeRepository.existsByEmail(employeeDTO.getEmail())) {
            throw new RuntimeException("Email đã tồn tại trong hệ thống");
        }

        // Kiểm tra số điện thoại đã tồn tại chưa
        if (employeeRepository.existsByPhone(employeeDTO.getPhone())) {
            throw new RuntimeException("Số điện thoại đã tồn tại trong hệ thống");
        }

        // Tìm phòng ban theo ID
        Department department = departmentRepository.findById(employeeDTO.getDepartmentId())
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy phòng ban với ID: " + employeeDTO.getDepartmentId()));

        // Tạo nhân viên mới
        Employee employee = new Employee();
        employee.setFullName(employeeDTO.getFullName());
        employee.setEmail(employeeDTO.getEmail());
        employee.setPhone(employeeDTO.getPhone());
        employee.setSalary(employeeDTO.getSalary());
        employee.setDepartment(department);

        return employeeRepository.save(employee);
    }
}