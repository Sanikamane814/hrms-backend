package com.hrms.dto.response;

import lombok.Data;
import java.time.LocalDate;

@Data
public class LeaveResponse {
    private Long id;
    private Long employeeId;
    private String employeeName;
    private LocalDate startDate;
    private LocalDate endDate;
    private String leaveType;
    private String reason;
    private String status;
    private Integer totalDays;
}