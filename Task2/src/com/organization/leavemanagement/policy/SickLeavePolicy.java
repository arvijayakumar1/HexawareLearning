package com.organization.leavemanagement.policy;

import com.organization.leavemanagement.exception.InvalidLeaveRequestException;
import com.organization.leavemanagement.model.Employee;
import com.organization.leavemanagement.model.LeaveRequest;

public class SickLeavePolicy implements LeavePolicy {

    @Override
    public void validateLeave(Employee employee, LeaveRequest request) {
        // Example rule: Sick leave max 5 consecutive days
        if (request.getNumberOfDays() > 5) {
            throw new InvalidLeaveRequestException("Sick leave cannot exceed 5 consecutive days.");
        }
    }
}