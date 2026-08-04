//////package com.hrms.controller;
//////
//////import com.hrms.dto.request.EmployeeRequest;
//////import com.hrms.dto.response.EmployeeResponse;
//////import com.hrms.dto.response.MessageResponse;
//////import com.hrms.service.EmployeeService;
//////import jakarta.validation.Valid;
//////import org.springframework.data.domain.Page;
//////import org.springframework.data.domain.Pageable;
//////import org.springframework.http.ResponseEntity;
//////import org.springframework.web.bind.annotation.*;
//////
//////@RestController
//////@RequestMapping("/api/employees")
//////@CrossOrigin(origins = "*")
//////public class EmployeeController {
//////
//////    private final EmployeeService employeeService;
//////
//////    public EmployeeController(EmployeeService employeeService) {
//////        this.employeeService = employeeService;
//////    }
//////
//////    @GetMapping
//////    public ResponseEntity<Page<EmployeeResponse>> getAllEmployees(Pageable pageable) {
//////        return ResponseEntity.ok(employeeService.getAllEmployees(pageable));
//////    }
//////
//////    @GetMapping("/{id}")
//////    public ResponseEntity<EmployeeResponse> getEmployeeById(@PathVariable Long id) {
//////        return ResponseEntity.ok(employeeService.getEmployeeById(id));
//////    }
//////
//////    @PostMapping
//////    public ResponseEntity<EmployeeResponse> createEmployee(@Valid @RequestBody EmployeeRequest request) {
//////        return ResponseEntity.ok(employeeService.createEmployee(request));
//////    }
//////
//////    @PutMapping("/{id}")
//////    public ResponseEntity<EmployeeResponse> updateEmployee(@PathVariable Long id,
//////                                                           @Valid @RequestBody EmployeeRequest request) {
//////        return ResponseEntity.ok(employeeService.updateEmployee(id, request));
//////    }
//////
//////    @DeleteMapping("/{id}")
//////    public ResponseEntity<?> deleteEmployee(@PathVariable Long id) {
//////        employeeService.deleteEmployee(id);
//////        return ResponseEntity.ok(new MessageResponse("Employee deleted successfully"));
//////    }
////
//////}
////
////
////
////
////
////
////package com.hrms.controller;
////
////import com.hrms.dto.request.EmployeeRequest;
////import com.hrms.dto.response.EmployeeResponse;
////import com.hrms.dto.response.MessageResponse;
////import com.hrms.service.EmployeeService;
////import jakarta.validation.Valid;
////import org.springframework.data.domain.Page;
////import org.springframework.data.domain.Pageable;
////import org.springframework.http.ResponseEntity;
////import org.springframework.web.bind.annotation.*;
////
////@RestController
////@RequestMapping("/api/employees")
////@CrossOrigin(origins = "*", allowedHeaders = "*", allowCredentials = "false")
////public class EmployeeController {
////
////    private final EmployeeService employeeService;
////
////    public EmployeeController(EmployeeService employeeService) {
////        this.employeeService = employeeService;
////    }
////
////    @GetMapping
////    public ResponseEntity<Page<EmployeeResponse>> getAllEmployees(Pageable pageable) {
////        return ResponseEntity.ok(employeeService.getAllEmployees(pageable));
////    }
////
////    @GetMapping("/{id}")
////    public ResponseEntity<EmployeeResponse> getEmployeeById(@PathVariable Long id) {
////        return ResponseEntity.ok(employeeService.getEmployeeById(id));
////    }
////
////    @PostMapping
////    public ResponseEntity<EmployeeResponse> createEmployee(@Valid @RequestBody EmployeeRequest request) {
////        return ResponseEntity.ok(employeeService.createEmployee(request));
////    }
////
////    @PutMapping("/{id}")
////    public ResponseEntity<EmployeeResponse> updateEmployee(@PathVariable Long id,
////                                                           @Valid @RequestBody EmployeeRequest request) {
////        return ResponseEntity.ok(employeeService.updateEmployee(id, request));
////    }
////
////    @DeleteMapping("/{id}")
////    public ResponseEntity<?> deleteEmployee(@PathVariable Long id) {
////        employeeService.deleteEmployee(id);
////        return ResponseEntity.ok(new MessageResponse("Employee deleted successfully"));
////    }
////}
//
//
//
//
//package com.hrms.controller;
//
//import com.hrms.dto.request.EmployeeRequest;
//import com.hrms.dto.response.EmployeeResponse;
//import com.hrms.dto.response.MessageResponse;
//import com.hrms.service.EmployeeService;
//import jakarta.validation.Valid;
//import org.springframework.data.domain.Page;
//import org.springframework.data.domain.Pageable;
//import org.springframework.http.ResponseEntity;
//import org.springframework.security.core.context.SecurityContextHolder;
//import org.springframework.security.core.userdetails.UserDetails;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.HashMap;
//import java.util.Map;
//
//@RestController
//@RequestMapping("/api/employees")
//@CrossOrigin(origins = "*", allowedHeaders = "*")
//public class EmployeeController {
//
//    private final EmployeeService employeeService;
//
//    public EmployeeController(EmployeeService employeeService) {
//        this.employeeService = employeeService;
//    }
//
//    @GetMapping
//    public ResponseEntity<Page<EmployeeResponse>> getAllEmployees(Pageable pageable) {
//        return ResponseEntity.ok(employeeService.getAllEmployees(pageable));
//    }
//
//    @GetMapping("/{id}")
//    public ResponseEntity<EmployeeResponse> getEmployeeById(@PathVariable Long id) {
//        return ResponseEntity.ok(employeeService.getEmployeeById(id));
//    }
//
//    @PostMapping
//    public ResponseEntity<EmployeeResponse> createEmployee(@Valid @RequestBody EmployeeRequest request) {
//        return ResponseEntity.ok(employeeService.createEmployee(request));
//    }
//
//    @PutMapping("/{id}")
//    public ResponseEntity<EmployeeResponse> updateEmployee(@PathVariable Long id,
//                                                           @Valid @RequestBody EmployeeRequest request) {
//        return ResponseEntity.ok(employeeService.updateEmployee(id, request));
//    }
//
//    @DeleteMapping("/{id}")
//    public ResponseEntity<?> deleteEmployee(@PathVariable Long id) {
//        employeeService.deleteEmployee(id);
//        return ResponseEntity.ok(new MessageResponse("Employee deleted successfully"));
//    }
//
//    @GetMapping("/profile")
//    public ResponseEntity<?> getMyProfile() {
//        try {
//            String email = getCurrentUserEmail();
//            EmployeeResponse profile = employeeService.getEmployeeByEmail(email);
//            return ResponseEntity.ok(profile);
//        } catch (Exception e) {
//            Map<String, String> error = new HashMap<>();
//            error.put("error", e.getMessage());
//            return ResponseEntity.badRequest().body(error);
//        }
//    }
//
//    @PutMapping("/profile")
//    public ResponseEntity<?> updateMyProfile(@RequestBody EmployeeRequest request) {
//        try {
//            String email = getCurrentUserEmail();
//            EmployeeResponse updated = employeeService.updateEmployeeByEmail(email, request);
//            return ResponseEntity.ok(updated);
//        } catch (Exception e) {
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

import com.hrms.dto.request.EmployeeRequest;
import com.hrms.dto.response.EmployeeResponse;
import com.hrms.dto.response.MessageResponse;
import com.hrms.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/employees")
@CrossOrigin(origins = "*", allowedHeaders = "*", allowCredentials = "false")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @GetMapping
    public ResponseEntity<Page<EmployeeResponse>> getAllEmployees(Pageable pageable) {
        return ResponseEntity.ok(employeeService.getAllEmployees(pageable));
    }

    @GetMapping("/{id}")
    public ResponseEntity<EmployeeResponse> getEmployeeById(@PathVariable Long id) {
        return ResponseEntity.ok(employeeService.getEmployeeById(id));
    }

    @PostMapping
    public ResponseEntity<EmployeeResponse> createEmployee(@Valid @RequestBody EmployeeRequest request) {
        return ResponseEntity.ok(employeeService.createEmployee(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<EmployeeResponse> updateEmployee(@PathVariable Long id,
                                                           @Valid @RequestBody EmployeeRequest request) {
        return ResponseEntity.ok(employeeService.updateEmployee(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteEmployee(@PathVariable Long id) {
        employeeService.deleteEmployee(id);
        return ResponseEntity.ok(new MessageResponse("Employee deleted successfully"));
    }
}