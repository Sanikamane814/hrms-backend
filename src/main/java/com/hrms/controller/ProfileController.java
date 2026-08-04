//package com.hrms.controller;
//
//import com.hrms.entity.Employee;
//import com.hrms.repository.EmployeeRepository;
//import org.springframework.http.ResponseEntity;
//import org.springframework.security.core.context.SecurityContextHolder;
//import org.springframework.security.core.userdetails.UserDetails;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.HashMap;
//import java.util.Map;
//
//@RestController
//@RequestMapping("/api/profile")
//@CrossOrigin(origins = "*", allowedHeaders = "*")
//public class ProfileController {
//
//    private final EmployeeRepository employeeRepository;
//
//    public ProfileController(EmployeeRepository employeeRepository) {
//        this.employeeRepository = employeeRepository;
//    }
//
//    @GetMapping
//    public ResponseEntity<?> getProfile() {
//        try {
//            String email = getCurrentUserEmail();
//            Employee employee = employeeRepository.findByEmail(email)
//                    .orElseThrow(() -> new RuntimeException("User not found"));
//
//            Map<String, Object> profile = new HashMap<>();
//            profile.put("id", employee.getId());
//            profile.put("firstName", employee.getFirstName());
//            profile.put("lastName", employee.getLastName());
//            profile.put("email", employee.getEmail());
//            profile.put("phone", employee.getPhone() != null ? employee.getPhone() : "");
//            profile.put("designation", employee.getDesignation() != null ? employee.getDesignation() : "");
//            profile.put("address", employee.getAddress() != null ? employee.getAddress() : "");
//            profile.put("department", employee.getDepartment() != null ? employee.getDepartment().getName() : "");
//
//            return ResponseEntity.ok(profile);
//        } catch (Exception e) {
//            Map<String, String> error = new HashMap<>();
//            error.put("error", e.getMessage());
//            return ResponseEntity.badRequest().body(error);
//        }
//    }
//
//    @PutMapping
//    public ResponseEntity<?> updateProfile(@RequestBody Map<String, Object> updates) {
//        try {
//            System.out.println("=== PROFILE UPDATE REQUEST ===");
//            System.out.println("Received updates: " + updates);
//
//            String email = getCurrentUserEmail();
//            System.out.println("Updating profile for: " + email);
//
//            Employee employee = employeeRepository.findByEmail(email)
//                    .orElseThrow(() -> new RuntimeException("User not found"));
//
//            // Update only fields that are present
//            if (updates.containsKey("firstName")) {
//                employee.setFirstName((String) updates.get("firstName"));
//                System.out.println("Updated firstName to: " + updates.get("firstName"));
//            }
//            if (updates.containsKey("lastName")) {
//                employee.setLastName((String) updates.get("lastName"));
//                System.out.println("Updated lastName to: " + updates.get("lastName"));
//            }
//            if (updates.containsKey("phone")) {
//                employee.setPhone((String) updates.get("phone"));
//                System.out.println("Updated phone to: " + updates.get("phone"));
//            }
//            if (updates.containsKey("designation")) {
//                employee.setDesignation((String) updates.get("designation"));
//                System.out.println("Updated designation to: " + updates.get("designation"));
//            }
//            if (updates.containsKey("address")) {
//                employee.setAddress((String) updates.get("address"));
//                System.out.println("Updated address to: " + updates.get("address"));
//            }
//
//            Employee updated = employeeRepository.save(employee);
//            System.out.println("Profile updated successfully!");
//
//            Map<String, Object> response = new HashMap<>();
//            response.put("id", updated.getId());
//            response.put("firstName", updated.getFirstName());
//            response.put("lastName", updated.getLastName());
//            response.put("email", updated.getEmail());
//            response.put("phone", updated.getPhone());
//            response.put("designation", updated.getDesignation());
//            response.put("address", updated.getAddress());
//            response.put("department", updated.getDepartment() != null ? updated.getDepartment().getName() : "");
//            response.put("message", "Profile updated successfully");
//
//            return ResponseEntity.ok(response);
//        } catch (Exception e) {
//            System.err.println("Error updating profile: " + e.getMessage());
//            e.printStackTrace();
//            Map<String, String> error = new HashMap<>();
//            error.put("error", e.getMessage());
//            return ResponseEntity.badRequest().body(error);
//        }
//    }
//
//    private String getCurrentUserEmail() {
//        Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
//        if (principal instanceof UserDetails) {
//            return ((UserDetails) principal).getUsername();
//        }
//        return principal.toString();
//    }
//}








package com.hrms.controller;

import com.hrms.entity.Employee;
import com.hrms.repository.EmployeeRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/profile")
@CrossOrigin(origins = "*", allowedHeaders = "*", allowCredentials = "false")
public class ProfileController {

    private final EmployeeRepository employeeRepository;

    public ProfileController(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    @GetMapping
    public ResponseEntity<?> getProfile() {
        try {
            String email = getCurrentUserEmail();
            System.out.println("Getting profile for: " + email);

            Employee employee = employeeRepository.findByEmail(email)
                    .orElseThrow(() -> new RuntimeException("User not found"));

            Map<String, Object> profile = new HashMap<>();
            profile.put("id", employee.getId());
            profile.put("firstName", employee.getFirstName());
            profile.put("lastName", employee.getLastName());
            profile.put("email", employee.getEmail());
            profile.put("phone", employee.getPhone() != null ? employee.getPhone() : "");
            profile.put("designation", employee.getDesignation() != null ? employee.getDesignation() : "");
            profile.put("address", employee.getAddress() != null ? employee.getAddress() : "");
            profile.put("department", employee.getDepartment() != null ? employee.getDepartment().getName() : "");
            profile.put("role", employee.getRoles().stream().findFirst().map(r -> r.getName()).orElse("EMPLOYEE"));

            return ResponseEntity.ok(profile);
        } catch (Exception e) {
            e.printStackTrace();
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }

    @PutMapping
    public ResponseEntity<?> updateProfile(@RequestBody Map<String, Object> updates) {
        try {
            System.out.println("=== PROFILE UPDATE REQUEST ===");
            System.out.println("Received updates: " + updates);

            String email = getCurrentUserEmail();
            System.out.println("Updating profile for: " + email);

            Employee employee = employeeRepository.findByEmail(email)
                    .orElseThrow(() -> new RuntimeException("User not found"));

            // Update only fields that are present and not null
            if (updates.containsKey("firstName") && updates.get("firstName") != null) {
                employee.setFirstName((String) updates.get("firstName"));
                System.out.println("Updated firstName to: " + updates.get("firstName"));
            }
            if (updates.containsKey("lastName") && updates.get("lastName") != null) {
                employee.setLastName((String) updates.get("lastName"));
                System.out.println("Updated lastName to: " + updates.get("lastName"));
            }
            if (updates.containsKey("phone") && updates.get("phone") != null) {
                employee.setPhone((String) updates.get("phone"));
                System.out.println("Updated phone to: " + updates.get("phone"));
            }
            if (updates.containsKey("designation") && updates.get("designation") != null) {
                employee.setDesignation((String) updates.get("designation"));
                System.out.println("Updated designation to: " + updates.get("designation"));
            }
            if (updates.containsKey("address") && updates.get("address") != null) {
                employee.setAddress((String) updates.get("address"));
                System.out.println("Updated address to: " + updates.get("address"));
            }

            Employee updated = employeeRepository.save(employee);
            System.out.println("Profile updated successfully!");

            Map<String, Object> response = new HashMap<>();
            response.put("id", updated.getId());
            response.put("firstName", updated.getFirstName());
            response.put("lastName", updated.getLastName());
            response.put("email", updated.getEmail());
            response.put("phone", updated.getPhone());
            response.put("designation", updated.getDesignation());
            response.put("address", updated.getAddress());
            response.put("department", updated.getDepartment() != null ? updated.getDepartment().getName() : "");
            response.put("message", "Profile updated successfully");

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            e.printStackTrace();
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }

    private String getCurrentUserEmail() {
        Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        if (principal instanceof UserDetails) {
            return ((UserDetails) principal).getUsername();
        }
        return principal.toString();
    }
}