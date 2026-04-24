package com.avinash.pharmacy.services;

import com.avinash.pharmacy.DTO.request.EmployeeCreationRequestDTO;
import com.avinash.pharmacy.DTO.response.EmployeeCreationResponseDTO;
import com.avinash.pharmacy.exceptions.EmployeeAlreadyExistsException;
import com.avinash.pharmacy.exceptions.UserNotFoundException;
import com.avinash.pharmacy.models.Employee;
import com.avinash.pharmacy.repositories.EmployeeRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.Optional;

@Service
@RequiredArgsConstructor
@Validated
public class EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final PasswordEncoder passwordEncoder;

    private EmployeeCreationResponseDTO mapToEmployeeCreationResponseDTO(Employee entity){
        return EmployeeCreationResponseDTO.builder()
                .employeeId("IIPL-" + entity.getId().toString())
                .employeeName(entity.getEmployeeName())
                .employeeRole(entity.getRole())
                .build();
    }


    public Optional<Employee> getEmployeeByEmployeeName(String employeeName){
        return this.employeeRepository.findEmployeeByEmployeeNameIgnoreCase(employeeName);
    }

    public Optional<Employee> getEmployeeById(Long id) {
        return this.employeeRepository.findById(id);
    }

    @PreAuthorize("hasRole('ADMIN')")
    public EmployeeCreationResponseDTO insertEmployee(@Valid EmployeeCreationRequestDTO dto) throws EmployeeAlreadyExistsException{

        Optional<Employee> existingEmployee = this.getEmployeeById(dto.getEmployeeId());
        if (existingEmployee.isPresent())
            throw new EmployeeAlreadyExistsException("Employee already exists with Username : " + dto.getEmployeeName());

        Employee employee = Employee.builder()
                .id(dto.getEmployeeId())
                .role(dto.getEmployeeRole())
                .employeeName(dto.getEmployeeName().toUpperCase().trim())
                .password(passwordEncoder.encode(dto.getPassword()))
                .build();

        Employee saved = this.employeeRepository.save(employee);
        return this.mapToEmployeeCreationResponseDTO(saved);
    }
}
