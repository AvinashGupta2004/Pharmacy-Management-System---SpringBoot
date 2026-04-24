package com.avinash.pharmacy.security;

import com.avinash.pharmacy.exceptions.UserNotFoundException;
import com.avinash.pharmacy.models.Employee;
import com.avinash.pharmacy.repositories.EmployeeRepository;
import com.avinash.pharmacy.security.exceptions.EmployeeIdNotFoundException;
import com.avinash.pharmacy.services.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.NonNull;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class EmployeeDetailsService implements UserDetailsService {

    private final EmployeeRepository employeeRepository;

    @Override
    @Cacheable(value = "employeesByEmployeeName", key = "#employeeName")
    public UserDetails loadUserByUsername(@NonNull String employeeName) throws UsernameNotFoundException {
        Employee employee = this.employeeRepository
                .findEmployeeByEmployeeNameIgnoreCase(employeeName)
                .orElseThrow(() ->
                        new UserNotFoundException("No employee found with given Employee Name: " + employeeName));

        return EmployeeDetails.builder()
                .employee(employee)
                .build();
    }

    @Cacheable(value = "employeesByEmployeeId", key = "#employeeId")
    public EmployeeDetails loadEmployeeFromEmployeeId(Long employeeId) throws EmployeeIdNotFoundException {
        Employee employee = this.employeeRepository
                .findById(employeeId)
                .orElseThrow(() -> new EmployeeIdNotFoundException("No employee found with given Employee Id: " + employeeId, employeeId));

        return EmployeeDetails.builder()
                .employee(employee)
                .build();
    }
}
