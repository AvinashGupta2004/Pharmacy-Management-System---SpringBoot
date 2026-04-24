package com.avinash.pharmacy.exceptions;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

public class EmployeeAlreadyExistsException extends RuntimeException {

    public EmployeeAlreadyExistsException(String message) {
        super(message);
    }
}
