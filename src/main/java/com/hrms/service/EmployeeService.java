//package com.hrms.service;
//
//import com.hrms.dto.request.EmployeeRequest;
//import com.hrms.dto.response.EmployeeResponse;
//import org.springframework.data.domain.Page;
//import org.springframework.data.domain.Pageable;
//
//public interface EmployeeService {
//    Page<EmployeeResponse> getAllEmployees(Pageable pageable);
//    EmployeeResponse getEmployeeById(Long id);
//    EmployeeResponse createEmployee(EmployeeRequest request);
//    EmployeeResponse updateEmployee(Long id, EmployeeRequest request);
//    void deleteEmployee(Long id);
//}

package com.hrms.service;

import com.hrms.dto.request.EmployeeRequest;
import com.hrms.dto.response.EmployeeResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface EmployeeService {
    Page<EmployeeResponse> getAllEmployees(Pageable pageable);
    EmployeeResponse getEmployeeById(Long id);
    EmployeeResponse getEmployeeByEmail(String email);
    EmployeeResponse createEmployee(EmployeeRequest request);
    EmployeeResponse updateEmployee(Long id, EmployeeRequest request);
    EmployeeResponse updateEmployeeByEmail(String email, EmployeeRequest request);
    void deleteEmployee(Long id);
}