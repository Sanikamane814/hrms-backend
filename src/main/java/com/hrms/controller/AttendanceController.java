//package com.hrms.controller;
//
//import com.hrms.dto.request.AttendanceRequest;
//import com.hrms.dto.response.AttendanceResponse;
//import com.hrms.service.AttendanceService;
//import jakarta.validation.Valid;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//import java.util.List;
//
//@RestController
//@RequestMapping("/api/attendance")
//@CrossOrigin(origins = "*")
//public class AttendanceController {
//
//    private final AttendanceService attendanceService;
//
//    public AttendanceController(AttendanceService attendanceService) {
//        this.attendanceService = attendanceService;
//    }
//
//    @PostMapping("/check-in")
//    public ResponseEntity<AttendanceResponse> checkIn(@Valid @RequestBody AttendanceRequest request) {
//        return ResponseEntity.ok(attendanceService.checkIn(request));
//    }
//
//    @PostMapping("/check-out")
//    public ResponseEntity<AttendanceResponse> checkOut(@Valid @RequestBody AttendanceRequest request) {
//        return ResponseEntity.ok(attendanceService.checkOut(request));
//    }
//
//    @GetMapping("/employee/{employeeId}")
//    public ResponseEntity<List<AttendanceResponse>> getAttendanceByEmployee(@PathVariable Long employeeId) {
//        return ResponseEntity.ok(attendanceService.getAttendanceByEmployee(employeeId));
//    }
//}







package com.hrms.controller;

import com.hrms.dto.request.AttendanceRequest;
import com.hrms.dto.response.AttendanceResponse;
import com.hrms.service.AttendanceService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/attendance")
@CrossOrigin(origins = "*", allowedHeaders = "*", allowCredentials = "false")
public class AttendanceController {

    private final AttendanceService attendanceService;

    public AttendanceController(AttendanceService attendanceService) {
        this.attendanceService = attendanceService;
    }

    @PostMapping("/check-in")
    public ResponseEntity<AttendanceResponse> checkIn(@Valid @RequestBody AttendanceRequest request) {
        return ResponseEntity.ok(attendanceService.checkIn(request));
    }

    @PostMapping("/check-out")
    public ResponseEntity<AttendanceResponse> checkOut(@Valid @RequestBody AttendanceRequest request) {
        return ResponseEntity.ok(attendanceService.checkOut(request));
    }

    @GetMapping("/employee/{employeeId}")
    public ResponseEntity<List<AttendanceResponse>> getAttendanceByEmployee(@PathVariable Long employeeId) {
        return ResponseEntity.ok(attendanceService.getAttendanceByEmployee(employeeId));
    }
}