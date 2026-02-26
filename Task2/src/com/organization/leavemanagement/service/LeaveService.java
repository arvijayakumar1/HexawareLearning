package com.organization.leavemanagement.service;

import com.organization.leavemanagement.exception.InsufficientLeaveBalanceException;
import com.organization.leavemanagement.exception.InvalidLeaveRequestException;
import com.organization.leavemanagement.model.Employee;
import com.organization.leavemanagement.model.LeaveRequest;
import com.organization.leavemanagement.model.LeaveStatus;
import com.organization.leavemanagement.policy.LeavePolicy;
import com.organization.leavemanagement.repository.LeaveRequestRepository;

public class LeaveService {

    private final LeaveRequestRepository repository;

    public LeaveService(LeaveRequestRepository repository) {
        this.repository = repository;
    }

    // Composition: policy object is used inside service workflow
    public void processLeave(LeaveRequest request, LeavePolicy policy) {

        Employee employee = request.getEmployee();

        // 1) Validate basic rules
        if (request.getNumberOfDays() <= 0) {
            request.setStatus(LeaveStatus.REJECTED);
            throw new InvalidLeaveRequestException("Leave days must be greater than 0.");
        }
        if (request.getReason() == null || request.getReason().trim().isEmpty()) {
            request.setStatus(LeaveStatus.REJECTED);
            throw new InvalidLeaveRequestException("Reason cannot be blank.");
        }

        // Employee type rule (Permanent 20 / Contract 10) - yearly max allowed
        if (request.getNumberOfDays() > employee.calculateMaxAllowedLeave()) {
            request.setStatus(LeaveStatus.REJECTED);
            throw new InvalidLeaveRequestException(
                    "This employee type can apply maximum " + employee.calculateMaxAllowedLeave() + " leaves per year."
            );
        }

        // 2) Apply policy rules (CASUAL/SICK/EARNED)
        policy.validateLeave(employee, request);

        // 3) Deduct balance only if all validations pass
        if (request.getNumberOfDays() > employee.getLeaveBalance()) {
            request.setStatus(LeaveStatus.REJECTED);
            throw new InsufficientLeaveBalanceException("Insufficient leave balance.");
        }

        employee.deductLeave(request.getNumberOfDays());

        // 4) Change status
        request.setStatus(LeaveStatus.APPROVED);

        // Save request
        repository.save(request);
    }
}