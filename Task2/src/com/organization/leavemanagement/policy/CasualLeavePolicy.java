package com.organization.leavemanagement.policy;

import com.organization.leavemanagement.exception.InvalidLeaveRequestException;
import com.organization.leavemanagement.model.Employee;
import com.organization.leavemanagement.model.LeaveRequest;

public class CasualLeavePolicy implements LeavePolicy {

    @Override
    public void validateLeave(Employee employee, LeaveRequest request) {
        // Example rule: Casual leave max 3 days per request
        if (request.getNumberOfDays() > 3) {
            throw new InvalidLeaveRequestException("Casual leave cannot exceed 3 days per request.");
        }
    }
}