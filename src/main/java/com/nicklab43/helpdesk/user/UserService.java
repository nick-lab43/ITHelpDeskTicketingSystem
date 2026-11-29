package com.nicklab43.helpdesk.user;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@Transactional
public class UserService {
    private final UserRepository repository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository repository, PasswordEncoder passwordEncoder) {
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
    }

    public UserResponse create(UserRequest request) {
        if (repository.existsByEmailIgnoreCase(request.email().trim())) {
            throw new IllegalArgumentException("An account with this email already exists.");
        }
        User user = new User(request.email().trim().toLowerCase(), request.firstName().trim(),
                request.lastName().trim(), passwordEncoder.encode(request.password()),
                request.role() == null ? Role.REQUESTER : request.role());
        return UserResponse.from(repository.save(user));
    }

    @Transactional(readOnly = true)
    public List<UserResponse> findAll() {
        return repository.findAll().stream().map(UserResponse::from).toList();
    }

    @Transactional(readOnly = true)
    public UserResponse findById(Long id) {
        return UserResponse.from(getUser(id));
    }

    public UserResponse update(Long id, UserRequest request) {
        User user = getUser(id);
        if (!user.getEmail().equalsIgnoreCase(request.email().trim())
                && repository.existsByEmailIgnoreCase(request.email().trim())) {
            throw new IllegalArgumentException("An account with this email already exists.");
        }
        user.setEmail(request.email().trim().toLowerCase());
        user.setFirstName(request.firstName().trim());
        user.setLastName(request.lastName().trim());
        if (request.password() != null && !request.password().isBlank()) {
            user.setPassword(passwordEncoder.encode(request.password()));
        }
        if (request.role() != null) user.setRole(request.role());
        return UserResponse.from(repository.save(user));
    }

    public void disable(Long id) {
        User user = getUser(id);
        user.setEnabled(false);
        repository.save(user);
    }

    private User getUser(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new UserNotFoundException(id));
    }
}
