package com.avinash.pharmacy.security;

import com.avinash.pharmacy.models.Employee;
import com.avinash.pharmacy.security.exceptions.EmployeeIdNotFoundException;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Objects;

@Component
@RequiredArgsConstructor
public class EmployeeAuthenticationProvider implements AuthenticationProvider {
    private final EmployeeDetailsService employeeDetailsService;
    private final PasswordEncoder passwordEncoder;

    @Override
    public @Nullable Authentication authenticate(Authentication authentication) throws AuthenticationException {
        Long employeeId = Objects
                .requireNonNull((Long) authentication.getPrincipal());
        String password = Objects
                .requireNonNull(authentication.getCredentials()).toString();

        EmployeeDetails details = employeeDetailsService
                .loadEmployeeFromEmployeeId(employeeId);

        if (!passwordEncoder.matches(password, details.getPassword())){
            throw new BadCredentialsException("Invalid Password");
        }
        return new EmployeeAuthenticationToken(
                details,
                null,
                details.getAuthorities()
        );
    }

    @Override
    public boolean supports(@NonNull Class<?> authentication) {
        return EmployeeAuthenticationToken.class.isAssignableFrom(authentication);
    }
}
