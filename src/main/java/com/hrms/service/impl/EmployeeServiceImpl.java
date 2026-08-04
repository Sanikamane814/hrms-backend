//package com.hrms.service.impl;
//
//import com.hrms.dto.request.EmployeeRequest;
//import com.hrms.dto.response.EmployeeResponse;
//import com.hrms.entity.Employee;
//import com.hrms.entity.Role;
//import com.hrms.entity.Department;
//import com.hrms.repository.EmployeeRepository;
//import com.hrms.repository.RoleRepository;
//import com.hrms.repository.DepartmentRepository;
//import com.hrms.service.EmployeeService;
//import org.springframework.data.domain.Page;
//import org.springframework.data.domain.Pageable;
//import org.springframework.security.crypto.password.PasswordEncoder;
//import org.springframework.stereotype.Service;
//import org.springframework.transaction.annotation.Transactional;
//import java.util.HashSet;
//import java.util.Set;
//import java.util.stream.Collectors;
//
//@Service
//public class EmployeeServiceImpl implements EmployeeService {
//
//    private final EmployeeRepository employeeRepository;
//    private final RoleRepository roleRepository;
//    private final DepartmentRepository departmentRepository;
//    private final PasswordEncoder passwordEncoder;
//
//    public EmployeeServiceImpl(EmployeeRepository employeeRepository,
//                               RoleRepository roleRepository,
//                               DepartmentRepository departmentRepository,
//                               PasswordEncoder passwordEncoder) {
//        this.employeeRepository = employeeRepository;
//        this.roleRepository = roleRepository;
//        this.departmentRepository = departmentRepository;
//        this.passwordEncoder = passwordEncoder;
//    }
//
//    @Override
//    public Page<EmployeeResponse> getAllEmployees(Pageable pageable) {
//        return employeeRepository.findAll(pageable).map(this::convertToResponse);
//    }
//
//    @Override
//    public EmployeeResponse getEmployeeById(Long id) {
//        Employee employee = employeeRepository.findById(id)
//                .orElseThrow(() -> new RuntimeException("Employee not found with id: " + id));
//        return convertToResponse(employee);
//    }
//
//    @Override
//    @Transactional
//    public EmployeeResponse createEmployee(EmployeeRequest request) {
//        if (employeeRepository.existsByEmail(request.getEmail())) {
//            throw new RuntimeException("Email already exists!");
//        }
//
//        Employee employee = new Employee();
//        employee.setFirstName(request.getFirstName());
//        employee.setLastName(request.getLastName());
//        employee.setEmail(request.getEmail());
//        employee.setPhone(request.getPhone());
//        employee.setDesignation(request.getDesignation());
//        employee.setSalary(request.getSalary());
//        employee.setJoiningDate(request.getJoiningDate());
//        employee.setEmployeeId("EMP" + System.currentTimeMillis());
//        employee.setPassword(passwordEncoder.encode("password@123"));
//
//        if (request.getDepartmentId() != null) {
//            Department department = departmentRepository.findById(request.getDepartmentId())
//                    .orElseThrow(() -> new RuntimeException("Department not found"));
//            employee.setDepartment(department);
//        }
//
//        Set<Role> roles = new HashSet<>();
//        if (request.getRoleIds() != null && !request.getRoleIds().isEmpty()) {
//            request.getRoleIds().forEach(roleId -> {
//                Role role = roleRepository.findById(roleId)
//                        .orElseThrow(() -> new RuntimeException("Role not found: " + roleId));
//                roles.add(role);
//            });
//        } else {
//            Role defaultRole = roleRepository.findByName("EMPLOYEE")
//                    .orElseThrow(() -> new RuntimeException("Default role not found"));
//            roles.add(defaultRole);
//        }
//        employee.setRoles(roles);
//
//        Employee savedEmployee = employeeRepository.save(employee);
//        return convertToResponse(savedEmployee);
//    }
//
//    @Override
//    @Transactional
//    public EmployeeResponse updateEmployee(Long id, EmployeeRequest request) {
//        Employee employee = employeeRepository.findById(id)
//                .orElseThrow(() -> new RuntimeException("Employee not found with id: " + id));
//
//        employee.setFirstName(request.getFirstName());
//        employee.setLastName(request.getLastName());
//        employee.setEmail(request.getEmail());
//        employee.setPhone(request.getPhone());
//        employee.setDesignation(request.getDesignation());
//        employee.setSalary(request.getSalary());
//        employee.setJoiningDate(request.getJoiningDate());
//
//        if (request.getDepartmentId() != null) {
//            Department department = departmentRepository.findById(request.getDepartmentId())
//                    .orElseThrow(() -> new RuntimeException("Department not found"));
//            employee.setDepartment(department);
//        }
//
//        Employee updatedEmployee = employeeRepository.save(employee);
//        return convertToResponse(updatedEmployee);
//    }
//
//    @Override
//    @Transactional
//    public void deleteEmployee(Long id) {
//        employeeRepository.deleteById(id);
//    }
//
//    private EmployeeResponse convertToResponse(Employee employee) {
//        EmployeeResponse response = new EmployeeResponse();
//        response.setId(employee.getId());
//        response.setEmployeeId(employee.getEmployeeId());
//        response.setFirstName(employee.getFirstName());
//        response.setLastName(employee.getLastName());
//        response.setEmail(employee.getEmail());
//        response.setPhone(employee.getPhone());
//        response.setJoiningDate(employee.getJoiningDate());
//        response.setDesignation(employee.getDesignation());
//        response.setSalary(employee.getSalary());
//        response.setProfileImage(employee.getProfileImage());
//
//        if (employee.getDepartment() != null) {
//            response.setDepartmentName(employee.getDepartment().getName());
//        }
//
//        if (employee.getRoles() != null && !employee.getRoles().isEmpty()) {
//            response.setRoles(employee.getRoles().stream()
//                    .map(Role::getName)
//                    .collect(Collectors.toSet()));
//        }
//
//        return response;
//    }
//}



package com.hrms.service.impl;

import com.hrms.dto.request.EmployeeRequest;
import com.hrms.dto.response.EmployeeResponse;
import com.hrms.entity.Employee;
import com.hrms.entity.Role;
import com.hrms.entity.Department;
import com.hrms.repository.EmployeeRepository;
import com.hrms.repository.RoleRepository;
import com.hrms.repository.DepartmentRepository;
import com.hrms.service.EmployeeService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final RoleRepository roleRepository;
    private final DepartmentRepository departmentRepository;
    private final PasswordEncoder passwordEncoder;

    public EmployeeServiceImpl(EmployeeRepository employeeRepository,
                               RoleRepository roleRepository,
                               DepartmentRepository departmentRepository,
                               PasswordEncoder passwordEncoder) {
        this.employeeRepository = employeeRepository;
        this.roleRepository = roleRepository;
        this.departmentRepository = departmentRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public Page<EmployeeResponse> getAllEmployees(Pageable pageable) {
        return employeeRepository.findAll(pageable).map(this::convertToResponse);
    }

    @Override
    public EmployeeResponse getEmployeeById(Long id) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found with id: " + id));
        return convertToResponse(employee);
    }

    @Override
    public EmployeeResponse getEmployeeByEmail(String email) {
        Employee employee = employeeRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Employee not found with email: " + email));
        return convertToResponse(employee);
    }

    @Override
    @Transactional
    public EmployeeResponse createEmployee(EmployeeRequest request) {
        if (employeeRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already exists!");
        }

        Employee employee = new Employee();
        employee.setFirstName(request.getFirstName());
        employee.setLastName(request.getLastName());
        employee.setEmail(request.getEmail());
        employee.setPhone(request.getPhone());
        employee.setDesignation(request.getDesignation());
        employee.setSalary(request.getSalary());
        employee.setJoiningDate(request.getJoiningDate());
        employee.setEmployeeId("EMP" + System.currentTimeMillis());
        employee.setPassword(passwordEncoder.encode("password@123"));

        if (request.getDepartmentId() != null) {
            Department department = departmentRepository.findById(request.getDepartmentId())
                    .orElseThrow(() -> new RuntimeException("Department not found"));
            employee.setDepartment(department);
        }

        Set<Role> roles = new HashSet<>();
        if (request.getRoleIds() != null && !request.getRoleIds().isEmpty()) {
            request.getRoleIds().forEach(roleId -> {
                Role role = roleRepository.findById(roleId)
                        .orElseThrow(() -> new RuntimeException("Role not found: " + roleId));
                roles.add(role);
            });
        } else {
            Role defaultRole = roleRepository.findByName("EMPLOYEE")
                    .orElseThrow(() -> new RuntimeException("Default role not found"));
            roles.add(defaultRole);
        }
        employee.setRoles(roles);

        Employee savedEmployee = employeeRepository.save(employee);
        return convertToResponse(savedEmployee);
    }

    @Override
    @Transactional
    public EmployeeResponse updateEmployee(Long id, EmployeeRequest request) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found with id: " + id));
        return updateEmployeeData(employee, request);
    }

    @Override
    @Transactional
    public EmployeeResponse updateEmployeeByEmail(String email, EmployeeRequest request) {
        Employee employee = employeeRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Employee not found with email: " + email));
        return updateEmployeeData(employee, request);
    }

    private EmployeeResponse updateEmployeeData(Employee employee, EmployeeRequest request) {
        employee.setFirstName(request.getFirstName());
        employee.setLastName(request.getLastName());
        employee.setEmail(request.getEmail());
        employee.setPhone(request.getPhone());
        employee.setDesignation(request.getDesignation());
        employee.setSalary(request.getSalary());
        employee.setJoiningDate(request.getJoiningDate());

        if (request.getDepartmentId() != null) {
            Department department = departmentRepository.findById(request.getDepartmentId())
                    .orElseThrow(() -> new RuntimeException("Department not found"));
            employee.setDepartment(department);
        }

        Employee updatedEmployee = employeeRepository.save(employee);
        return convertToResponse(updatedEmployee);
    }

    @Override
    @Transactional
    public void deleteEmployee(Long id) {
        employeeRepository.deleteById(id);
    }

    private EmployeeResponse convertToResponse(Employee employee) {
        EmployeeResponse response = new EmployeeResponse();
        response.setId(employee.getId());
        response.setEmployeeId(employee.getEmployeeId());
        response.setFirstName(employee.getFirstName());
        response.setLastName(employee.getLastName());
        response.setEmail(employee.getEmail());
        response.setPhone(employee.getPhone());
        response.setJoiningDate(employee.getJoiningDate());
        response.setDesignation(employee.getDesignation());
        response.setSalary(employee.getSalary());
        response.setProfileImage(employee.getProfileImage());

        if (employee.getDepartment() != null) {
            response.setDepartmentName(employee.getDepartment().getName());
        }

        if (employee.getRoles() != null && !employee.getRoles().isEmpty()) {
            response.setRoles(employee.getRoles().stream()
                    .map(Role::getName)
                    .collect(Collectors.toSet()));
        }

        return response;
    }
}