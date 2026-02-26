package com.organization.leavemanagement.main;

import com.organization.leavemanagement.exception.InsufficientLeaveBalanceException;
import com.organization.leavemanagement.exception.InvalidLeaveRequestException;
import com.organization.leavemanagement.model.*;
import com.organization.leavemanagement.policy.*;
import com.organization.leavemanagement.repository.LeaveRequestRepository;
import com.organization.leavemanagement.service.LeaveService;

public class LeaveManagementMain {

    public static void main(String[] args) {

        Employee emp1 = new PermanentEmployee("E101", "Vijay", 15);
        Employee emp2 = new ContractEmployee("C201", "Kumar", 8);

        LeaveRequestRepository repo = new LeaveRequestRepository();
        LeaveService service = new LeaveService(repo);

        // Example 1: Sick leave for Permanent employee
        LeaveRequest r1 = new LeaveRequest(emp1, LeaveType.SICK, 4, "Fever");
        LeavePolicy p1 = new SickLeavePolicy();

        try {
            service.processLeave(r1, p1);
            System.out.println("Request-1 Status: " + r1.getStatus() + " | Balance: " + emp1.getLeaveBalance());
        } catch (InvalidLeaveRequestException | InsufficientLeaveBalanceException e) {
            System.out.println("Request-1 Failed: " + e.getMessage() + " | Status: " + r1.getStatus());
        }

        // Example 2: Casual leave for Contract employee (will reject if >3 per request)
        LeaveRequest r2 = new LeaveRequest(emp2, LeaveType.CASUAL, 5, "Personal work");
        LeavePolicy p2 = new CasualLeavePolicy();

        try {
            service.processLeave(r2, p2);
            System.out.println("Request-2 Status: " + r2.getStatus() + " | Balance: " + emp2.getLeaveBalance());
        } catch (InvalidLeaveRequestException | InsufficientLeaveBalanceException e) {
            System.out.println("Request-2 Failed: " + e.getMessage() + " | Status: " + r2.getStatus());
        }

        System.out.println("Total Requests Stored: " + repo.findAll().size());
    }
}