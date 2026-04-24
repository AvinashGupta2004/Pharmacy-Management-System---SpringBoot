package com.avinash.pharmacy.security.exceptions;

import lombok.Getter;
import org.springframework.security.core.AuthenticationException;

@Getter
public class EmployeeIdNotFoundException extends AuthenticationException {

    private final Long employeeId;

    public EmployeeIdNotFoundException(String message, Long employeeId) {
        super(message);
        this.employeeId = employeeId;
    }
}
