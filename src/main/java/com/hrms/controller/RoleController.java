//package com.hrms.controller;
//
//import com.hrms.entity.Role;
//import com.hrms.repository.RoleRepository;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//import java.util.List;
//
//@RestController
//@RequestMapping("/api/roles")
//@CrossOrigin(origins = "*", allowedHeaders = "*")
//public class RoleController {
//
//    private final RoleRepository roleRepository;
//
//    public RoleController(RoleRepository roleRepository) {
//        this.roleRepository = roleRepository;
//    }
//
//    @GetMapping
//    public ResponseEntity<List<Role>> getAllRoles() {
//        return ResponseEntity.ok(roleRepository.findAll());
//    }
//}



package com.hrms.controller;

import com.hrms.entity.Role;
import com.hrms.repository.RoleRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/roles")
@CrossOrigin(origins = "*", allowedHeaders = "*")
public class RoleController {

    private final RoleRepository roleRepository;

    public RoleController(RoleRepository roleRepository) {
        this.roleRepository = roleRepository;
    }

    @GetMapping
    public ResponseEntity<List<Role>> getAllRoles() {
        return ResponseEntity.ok(roleRepository.findAll());
    }
}