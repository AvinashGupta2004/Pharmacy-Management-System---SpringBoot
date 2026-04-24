package com.avinash.pharmacy.controllers;

import com.avinash.pharmacy.DTO.request.EmployeeLoginRequestDTO;
import com.avinash.pharmacy.DTO.response.EmployeeLoginResponseDTO;
import com.avinash.pharmacy.security.EmployeeAuthenticationToken;
import com.avinash.pharmacy.security.EmployeeDetails;
import com.avinash.pharmacy.utils.JwtProperties;
import com.avinash.pharmacy.utils.JwtTokenProvider;
import jakarta.validation.Valid;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.core.Authentication;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Objects;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
@Validated
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final JwtTokenProvider jwtTokenProvider;
    private final JwtProperties jwtProperties;

    @PostMapping("/login")
    public ResponseEntity<?> login(@Valid @RequestBody EmployeeLoginRequestDTO dto){
        Authentication authentication = authenticationManager.authenticate(
                new EmployeeAuthenticationToken(
                        dto.getEmployeeId(),
                        dto.getPassword())
        );

        if (authentication.isAuthenticated()){
            EmployeeDetails details = Objects.requireNonNull(
                    (EmployeeDetails) authentication.getPrincipal());
            String token = jwtTokenProvider.generateToken(details);
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(new EmployeeLoginResponseDTO(
                            token,
                            "Bearer",
                            jwtProperties.getExpirationMs()
                    ));

        }
        else{
            return ResponseEntity
                    .status(HttpStatus.UNAUTHORIZED)
                    .body(new EmployeeLoginResponseDTO(
                            null, null, jwtProperties.getExpirationMs()
                    ));
        }
    }
}
