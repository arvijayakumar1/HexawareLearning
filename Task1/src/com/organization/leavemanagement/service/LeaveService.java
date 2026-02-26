package com.organization.leavemanagement.service;

import com.organization.leavemanagement.model.*;
import com.organization.leavemanagement.repository.EmployeeRepository;
import com.organization.leavemanagement.util.ValidationUtil;
import com.organization.leavemanagement.exception.*;

public class LeaveService {

    private EmployeeRepository repository;

    public LeaveService(EmployeeRepository repository) {
        this.repository = repository;
    }

    public void applyLeave(LeaveRequest request) {

        ValidationUtil.validateString(request.getEmployeeId(), "Employee ID");
        ValidationUtil.validateString(request.getReason(), "Reason");
        ValidationUtil.validatePositiveNumber(request.getNumberOfDays(), "Leave days");

        Employee employee = repository.findById(request.getEmployeeId());

        if (employee == null) {
            throw new EmployeeNotFoundException("Employee not found");
        }

        if (request.getNumberOfDays() > employee.getLeaveBalance()) {
            throw new InsufficientLeaveBalanceException("Insufficient leave balance");
        }

        if (request.getLeaveType() == LeaveType.SICK &&
                request.getNumberOfDays() > 5) {
            throw new InvalidLeaveRequestException("Maximum 5 consecutive sick leaves allowed");
        }

        if (employee.getTotalLeaveTakenThisYear() + request.getNumberOfDays() > 20) {
            throw new InvalidLeaveRequestException("Exceeded 20 leave days per year");
        }

        // Deduct only after validation passes
        employee.addLeaveDays(request.getNumberOfDays());
    }
}