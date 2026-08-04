package com.hrms.service;

import com.hrms.dto.request.AttendanceRequest;
import com.hrms.dto.response.AttendanceResponse;
import java.util.List;

public interface AttendanceService {
    AttendanceResponse checkIn(AttendanceRequest request);
    AttendanceResponse checkOut(AttendanceRequest request);
    List<AttendanceResponse> getAttendanceByEmployee(Long employeeId);
}