package com.organization.leavemanagement.policy;

import com.organization.leavemanagement.exception.InvalidLeaveRequestException;
import com.organization.leavemanagement.model.Employee;
import com.organization.leavemanagement.model.LeaveRequest;

public class EarnedLeavePolicy implements LeavePolicy {

    @Override
    public void validateLeave(Employee employee, LeaveRequest request) {
        // Example rule: Earned leave minimum 2 days per request
        if (request.getNumberOfDays() < 2) {
            throw new InvalidLeaveRequestException("Earned leave must be at least 2 days.");
        }
    }
}