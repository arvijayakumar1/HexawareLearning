package com.organization.leavemanagement.util;

import com.organization.leavemanagement.exception.InvalidLeaveRequestException;

public class ValidationUtil {

    public static void validateString(String value, String fieldName) {
        if (value == null || value.trim().isEmpty()) {
            throw new InvalidLeaveRequestException(fieldName + " cannot be blank");
        }
    }

    public static void validatePositiveNumber(int number, String fieldName) {
        if (number <= 0) {
            throw new InvalidLeaveRequestException(fieldName + " must be greater than 0");
        }
    }
}