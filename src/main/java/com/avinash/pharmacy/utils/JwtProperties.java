package com.avinash.pharmacy.utils;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.Getter;
import org.hibernate.validator.constraints.Length;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.validation.annotation.Validated;

@Component
@Validated
@Getter
public class JwtProperties {

    @Value("${spring.application.jwt.secret}")
    @NotBlank(message = "Configured Jwt Secret Key cannot be left Empty!")
    @Length(min = 32, max = 32, message = "Secret key should be of 32 characters.")
    private String secretKey;

    @Value("${spring.application.jwt.expiration-ms}")
    @NotNull(message = "Expiration Ms is required!")
    private Long expirationMs;
}
