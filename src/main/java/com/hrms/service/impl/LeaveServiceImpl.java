package com.hrms.service.impl;

import com.hrms.dto.request.LeaveRequest;
import com.hrms.dto.response.LeaveResponse;
import com.hrms.entity.Leave;
import com.hrms.entity.Employee;
import com.hrms.repository.LeaveRepository;
import com.hrms.repository.EmployeeRepository;
import com.hrms.service.LeaveService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class LeaveServiceImpl implements LeaveService {

    private final LeaveRepository leaveRepository;
    private final EmployeeRepository employeeRepository;

    public LeaveServiceImpl(LeaveRepository leaveRepository,
                            EmployeeRepository employeeRepository) {
        this.leaveRepository = leaveRepository;
        this.employeeRepository = employeeRepository;
    }

    @Override
    @Transactional
    public LeaveResponse applyLeave(LeaveRequest request) {
        Employee employee = employeeRepository.findById(request.getEmployeeId())
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        Leave leave = new Leave();
        leave.setEmployee(employee);
        leave.setStartDate(request.getStartDate());
        leave.setEndDate(request.getEndDate());
        leave.setLeaveType(request.getLeaveType());
        leave.setReason(request.getReason());
        leave.setStatus("PENDING");

        long days = ChronoUnit.DAYS.between(request.getStartDate(), request.getEndDate()) + 1;
        leave.setTotalDays((int) days);

        Leave savedLeave = leaveRepository.save(leave);
        return convertToResponse(savedLeave);
    }

    @Override
    @Transactional
    public LeaveResponse approveLeave(Long id) {
        Leave leave = leaveRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Leave not found"));
        leave.setStatus("APPROVED");
        Leave updatedLeave = leaveRepository.save(leave);
        return convertToResponse(updatedLeave);
    }

    @Override
    @Transactional
    public LeaveResponse rejectLeave(Long id) {
        Leave leave = leaveRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Leave not found"));
        leave.setStatus("REJECTED");
        Leave updatedLeave = leaveRepository.save(leave);
        return convertToResponse(updatedLeave);
    }

    @Override
    public List<LeaveResponse> getLeavesByEmployee(Long employeeId) {
        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        return leaveRepository.findByEmployee(employee).stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<LeaveResponse> getPendingLeaves() {
        return leaveRepository.findByStatus("PENDING").stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    private LeaveResponse convertToResponse(Leave leave) {
        LeaveResponse response = new LeaveResponse();
        response.setId(leave.getId());
        response.setEmployeeId(leave.getEmployee().getId());
        response.setEmployeeName(leave.getEmployee().getFirstName() + " " +
                leave.getEmployee().getLastName());
        response.setStartDate(leave.getStartDate());
        response.setEndDate(leave.getEndDate());
        response.setLeaveType(leave.getLeaveType());
        response.setReason(leave.getReason());
        response.setStatus(leave.getStatus());
        response.setTotalDays(leave.getTotalDays());
        return response;
    }
}