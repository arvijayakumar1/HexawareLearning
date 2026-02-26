package com.organization.leavemanagement.main;

import com.organization.leavemanagement.model.*;
import com.organization.leavemanagement.repository.EmployeeRepository;
import com.organization.leavemanagement.service.LeaveService;
import com.organization.leavemanagement.exception.*;

public class LeaveManagementApplication {

    public static void main(String[] args) {

        EmployeeRepository repository = new EmployeeRepository();
        LeaveService service = new LeaveService(repository);

        repository.addEmployee(new Employee("E101", "Vijay", 15));

        LeaveRequest request =
                new LeaveRequest("E101", LeaveType.SICK, 3, "Medical issue");

        try {
            service.applyLeave(request);
            System.out.println("Leave applied successfully.");
        } catch (EmployeeNotFoundException |
                 InvalidLeaveRequestException |
                 InsufficientLeaveBalanceException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}