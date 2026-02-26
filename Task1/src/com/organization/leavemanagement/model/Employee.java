package com.organization.leavemanagement.model;

public class Employee {

    private String employeeId;
    private String name;
    private int leaveBalance;
    private int totalLeaveTakenThisYear;

    public Employee(String employeeId, String name, int leaveBalance) {
        this.employeeId = employeeId;
        this.name = name;
        this.leaveBalance = leaveBalance;
        this.totalLeaveTakenThisYear = 0;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public String getName() {
        return name;
    }

    public int getLeaveBalance() {
        return leaveBalance;
    }

    public void setLeaveBalance(int leaveBalance) {
        this.leaveBalance = leaveBalance;
    }

    public int getTotalLeaveTakenThisYear() {
        return totalLeaveTakenThisYear;
    }

    public void addLeaveDays(int days) {
        this.totalLeaveTakenThisYear += days;
        this.leaveBalance -= days;
    }
}