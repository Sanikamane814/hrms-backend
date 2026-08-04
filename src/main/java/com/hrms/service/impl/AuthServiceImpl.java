package com.hrms.service.impl;

import com.hrms.config.JwtService;
import com.hrms.dto.request.LoginRequest;
import com.hrms.dto.request.SignupRequest;
import com.hrms.dto.response.JwtResponse;
import com.hrms.entity.Employee;
import com.hrms.entity.Role;
import com.hrms.repository.EmployeeRepository;
import com.hrms.repository.RoleRepository;
import com.hrms.service.AuthService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.HashSet;
import java.util.Set;

@Service
public class AuthServiceImpl implements AuthService {

    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final EmployeeRepository employeeRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthServiceImpl(AuthenticationManager authenticationManager,
                           JwtService jwtService,
                           EmployeeRepository employeeRepository,
                           RoleRepository roleRepository,
                           PasswordEncoder passwordEncoder) {
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
        this.employeeRepository = employeeRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public JwtResponse login(LoginRequest loginRequest) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        loginRequest.getEmail(),
                        loginRequest.getPassword()
                )
        );

        UserDetails userDetails = (UserDetails) authentication.getPrincipal();
        String token = jwtService.generateToken(userDetails);

        Employee employee = employeeRepository.findByEmail(loginRequest.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

        String role = employee.getRoles().stream()
                .findFirst()
                .map(Role::getName)
                .orElse("EMPLOYEE");

        return new JwtResponse(
                token,
                employee.getId(),
                employee.getEmail(),
                employee.getFirstName(),
                employee.getLastName(),
                role
        );
    }

    @Override
    @Transactional
    public void register(SignupRequest signupRequest) {
        if (employeeRepository.existsByEmail(signupRequest.getEmail())) {
            throw new RuntimeException("Email already in use!");
        }

        Employee employee = new Employee();
        employee.setFirstName(signupRequest.getFirstName());
        employee.setLastName(signupRequest.getLastName());
        employee.setEmail(signupRequest.getEmail());
        employee.setPassword(passwordEncoder.encode(signupRequest.getPassword()));
        employee.setEmployeeId(signupRequest.getEmployeeId() != null ?
                signupRequest.getEmployeeId() : "EMP" + System.currentTimeMillis());

        Set<Role> roles = new HashSet<>();
        Role defaultRole = roleRepository.findByName("EMPLOYEE")
                .orElseThrow(() -> new RuntimeException("Default role not found"));
        roles.add(defaultRole);
        employee.setRoles(roles);

        employeeRepository.save(employee);
    }
}