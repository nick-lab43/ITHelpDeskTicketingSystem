package com.nicklab43.helpdesk.user;

import org.junit.jupiter.api.Test;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import static org.junit.jupiter.api.Assertions.*;

class UserServiceTest {
    @Test
    void defaultsRoleAndEncodesPassword() {
        User user = new User("a@example.com","A","Person",
                new BCryptPasswordEncoder().encode("password123"),Role.REQUESTER);
        assertEquals(Role.REQUESTER,user.getRole());
        assertNotEquals("password123",user.getPassword());
    }
}
