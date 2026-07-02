package com.example.registrationprofile;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

public class LoginRequestTest {

    private LoginRequest loginRequest;

    @BeforeEach
    public void setup() {
        loginRequest = new LoginRequest();
    }

    @Test
    public void testGetEmail_DefaultValue() {
        assertNull(loginRequest.getEmail());
    }

    @Test
    public void testSetEmail_ValidValue() {
        String email = "test@example.com";
        loginRequest.setEmail(email);
        assertEquals(email, loginRequest.getEmail());
    }

    @Test
    public void testSetEmail_NullValue() {
        loginRequest.setEmail(null);
        assertNull(loginRequest.getEmail());
    }

    @Test
    public void testGetPassword_DefaultValue() {
        assertNull(loginRequest.getPassword());
    }

    @Test
    public void testSetPassword_ValidValue() {
        String password = "password123";
        loginRequest.setPassword(password);
        assertEquals(password, loginRequest.getPassword());
    }

    @Test
    public void testSetPassword_NullValue() {
        loginRequest.setPassword(null);
        assertNull(loginRequest.getPassword());
    }

    @Test
    public void testSetEmail_MultipleTimes() {
        String email1 = "test1@example.com";
        String email2 = "test2@example.com";
        loginRequest.setEmail(email1);
        loginRequest.setEmail(email2);
        assertEquals(email2, loginRequest.getEmail());
    }

    @Test
    public void testSetPassword_MultipleTimes() {
        String password1 = "password1";
        String password2 = "password2";
        loginRequest.setPassword(password1);
        loginRequest.setPassword(password2);
        assertEquals(password2, loginRequest.getPassword());
    }
}