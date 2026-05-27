package com.example.department.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ApiResponse<T> {
    private String status;  // "SUCCESS" hoặc "FAIL"
    private String message; // Thông báo chi tiết
    private T data;         // Dữ liệu trả về (có thể là object, list, hoặc map lỗi)
}