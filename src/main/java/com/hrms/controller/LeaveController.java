//package com.hrms.controller;
//
//import com.hrms.dto.request.LeaveRequest;
//import com.hrms.dto.response.LeaveResponse;
//import com.hrms.service.LeaveService;
//import jakarta.validation.Valid;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//import java.util.List;
//
//@RestController
//@RequestMapping("/api/leaves")
//@CrossOrigin(origins = "*")
//public class LeaveController {
//
//    private final LeaveService leaveService;
//
//    public LeaveController(LeaveService leaveService) {
//        this.leaveService = leaveService;
//    }
//
//    @PostMapping
//    public ResponseEntity<LeaveResponse> applyLeave(@Valid @RequestBody LeaveRequest request) {
//        return ResponseEntity.ok(leaveService.applyLeave(request));
//    }
//
//    @PutMapping("/{id}/approve")
//    public ResponseEntity<LeaveResponse> approveLeave(@PathVariable Long id) {
//        return ResponseEntity.ok(leaveService.approveLeave(id));
//    }
//
//    @PutMapping("/{id}/reject")
//    public ResponseEntity<LeaveResponse> rejectLeave(@PathVariable Long id) {
//        return ResponseEntity.ok(leaveService.rejectLeave(id));
//    }
//
//    @GetMapping("/employee/{employeeId}")
//    public ResponseEntity<List<LeaveResponse>> getLeavesByEmployee(@PathVariable Long employeeId) {
//        return ResponseEntity.ok(leaveService.getLeavesByEmployee(employeeId));
//    }
//
//    @GetMapping("/pending")
//    public ResponseEntity<List<LeaveResponse>> getPendingLeaves() {
//        return ResponseEntity.ok(leaveService.getPendingLeaves());
//    }
//}








package com.hrms.controller;

import com.hrms.dto.request.LeaveRequest;
import com.hrms.dto.response.LeaveResponse;
import com.hrms.service.LeaveService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/leaves")
@CrossOrigin(origins = "*", allowedHeaders = "*", allowCredentials = "false")
public class LeaveController {

    private final LeaveService leaveService;

    public LeaveController(LeaveService leaveService) {
        this.leaveService = leaveService;
    }

    @PostMapping
    public ResponseEntity<LeaveResponse> applyLeave(@Valid @RequestBody LeaveRequest request) {
        return ResponseEntity.ok(leaveService.applyLeave(request));
    }

    @PutMapping("/{id}/approve")
    public ResponseEntity<LeaveResponse> approveLeave(@PathVariable Long id) {
        return ResponseEntity.ok(leaveService.approveLeave(id));
    }

    @PutMapping("/{id}/reject")
    public ResponseEntity<LeaveResponse> rejectLeave(@PathVariable Long id) {
        return ResponseEntity.ok(leaveService.rejectLeave(id));
    }

    @GetMapping("/employee/{employeeId}")
    public ResponseEntity<List<LeaveResponse>> getLeavesByEmployee(@PathVariable Long employeeId) {
        return ResponseEntity.ok(leaveService.getLeavesByEmployee(employeeId));
    }

    @GetMapping("/pending")
    public ResponseEntity<List<LeaveResponse>> getPendingLeaves() {
        return ResponseEntity.ok(leaveService.getPendingLeaves());
    }
}