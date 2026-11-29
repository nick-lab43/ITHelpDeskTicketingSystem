package com.nicklab43.helpdesk.config;

import com.nicklab43.helpdesk.user.Role;
import com.nicklab43.helpdesk.user.User;
import com.nicklab43.helpdesk.user.UserRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

/**
 * Optional, environment-configured bootstrap for the first administrator.
 * Does nothing unless ADMIN_EMAIL and ADMIN_PASSWORD are both provided.
 */
@Configuration
public class AdminBootstrap {
    @Bean
    CommandLineRunner bootstrapAdmin(
            UserRepository users,
            PasswordEncoder encoder,
            @Value("${ADMIN_EMAIL:}") String email,
            @Value("${ADMIN_PASSWORD:}") String password,
            @Value("${ADMIN_FIRST_NAME:Admin}") String firstName,
            @Value("${ADMIN_LAST_NAME:System}") String lastName) {
        return args -> {
            if (email.isBlank() || password.isBlank()) return;
            if (password.length() < 12) {
                throw new IllegalStateException("ADMIN_PASSWORD must contain at least 12 characters.");
            }
            if (users.existsByEmailIgnoreCase(email.trim())) return;
            User admin = new User(email.trim().toLowerCase(), firstName.trim(), lastName.trim(),
                    encoder.encode(password), Role.ADMIN);
            users.save(admin);
        };
    }
}
