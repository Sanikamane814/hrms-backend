////package com.hrms.controller;
////
////import com.hrms.dto.request.LoginRequest;
////import com.hrms.dto.request.SignupRequest;
////import com.hrms.dto.response.JwtResponse;
////import com.hrms.dto.response.MessageResponse;
////import com.hrms.service.AuthService;
////import jakarta.validation.Valid;
////import org.springframework.http.ResponseEntity;
////import org.springframework.web.bind.annotation.*;
////
////@RestController
////@RequestMapping("/api/auth")
////@CrossOrigin(origins = "*", allowedHeaders = "*", allowCredentials = "false")  // ADD THIS
////public class AuthController {
////
////
////
////
////
////
////    private final AuthService authService;
////
////    public AuthController(AuthService authService) {
////        this.authService = authService;
////    }
////
////    @PostMapping("/login")
////    public ResponseEntity<?> login(@Valid @RequestBody LoginRequest loginRequest) {
////        JwtResponse response = authService.login(loginRequest);
////        return ResponseEntity.ok(response);
////    }
////
////    @PostMapping("/register")
////    public ResponseEntity<?> register(@Valid @RequestBody SignupRequest signupRequest) {
////        authService.register(signupRequest);
////        return ResponseEntity.ok(new MessageResponse("User registered successfully!"));
////    }
////}
//
//
//
//
//
//
//
//
//
//package com.hrms.controller;
//
//import com.hrms.dto.request.LoginRequest;
//import com.hrms.dto.request.SignupRequest;
//import com.hrms.dto.response.JwtResponse;
//import com.hrms.dto.response.MessageResponse;
//import com.hrms.service.AuthService;
//import jakarta.validation.Valid;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//@RestController
//@RequestMapping("/api/auth")
//@CrossOrigin(origins = "*", allowedHeaders = "*", allowCredentials = "false")
//public class AuthController {
//
//    private final AuthService authService;
//
//    public AuthController(AuthService authService) {
//        this.authService = authService;
//    }
//
//    @PostMapping("/login")
//    public ResponseEntity<?> login(@Valid @RequestBody LoginRequest loginRequest) {
//        JwtResponse response = authService.login(loginRequest);
//        return ResponseEntity.ok(response);
//    }
//
//    @PostMapping("/register")
//    public ResponseEntity<?> register(@Valid @RequestBody SignupRequest signupRequest) {
//        authService.register(signupRequest);
//        return ResponseEntity.ok(new MessageResponse("User registered successfully!"));
//    }
//}



package com.hrms.controller;

import com.hrms.dto.request.LoginRequest;
import com.hrms.dto.request.SignupRequest;
import com.hrms.dto.response.JwtResponse;
import com.hrms.dto.response.MessageResponse;
import com.hrms.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:5173",
        allowedHeaders = "*",
        allowCredentials = "true",
        methods = {RequestMethod.GET, RequestMethod.POST, RequestMethod.PUT, RequestMethod.DELETE, RequestMethod.OPTIONS})
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@Valid @RequestBody LoginRequest loginRequest) {
        JwtResponse response = authService.login(loginRequest);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@Valid @RequestBody SignupRequest signupRequest) {
        authService.register(signupRequest);
        return ResponseEntity.ok(new MessageResponse("User registered successfully!"));
    }
}