package com.hrms.repository;

import com.hrms.entity.Attendance;
import com.hrms.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface AttendanceRepository extends JpaRepository<Attendance, Long> {
    Optional<Attendance> findByEmployeeAndCheckInBetween(
            Employee employee,
            LocalDateTime start,
            LocalDateTime end
    );
    List<Attendance> findByEmployee(Employee employee);
}