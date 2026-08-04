package com.hrms.service;

import com.hrms.dto.request.LeaveRequest;
import com.hrms.dto.response.LeaveResponse;
import java.util.List;

public interface LeaveService {
    LeaveResponse applyLeave(LeaveRequest request);
    LeaveResponse approveLeave(Long id);
    LeaveResponse rejectLeave(Long id);
    List<LeaveResponse> getLeavesByEmployee(Long employeeId);
    List<LeaveResponse> getPendingLeaves();
}