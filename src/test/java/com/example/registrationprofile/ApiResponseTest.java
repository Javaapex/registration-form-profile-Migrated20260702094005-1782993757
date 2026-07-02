package com.example.registrationprofile;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class ApiResponseTest {

    private ApiResponse apiResponse;

    @BeforeEach
    public void setup() {
        apiResponse = new ApiResponse(true, "Test message");
    }

    @Test
    public void testConstructorSuccess() {
        ApiResponse response = new ApiResponse(true, "Test message");
        assertEquals(true, response.isSuccess());
        assertEquals("Test message", response.getMessage());
    }

    @Test
    public void testConstructorFailure() {
        ApiResponse response = new ApiResponse(false, "Test message");
        assertEquals(false, response.isSuccess());
        assertEquals("Test message", response.getMessage());
    }

    @Test
    public void testSetSuccess() {
        apiResponse.setSuccess(false);
        assertEquals(false, apiResponse.isSuccess());
    }

    @Test
    public void testSetMessage() {
        apiResponse.setMessage("New message");
        assertEquals("New message", apiResponse.getMessage());
    }

    @Test
    public void testIsSuccess() {
        assertEquals(true, apiResponse.isSuccess());
        apiResponse.setSuccess(false);
        assertEquals(false, apiResponse.isSuccess());
    }

    @Test
    public void testGetMessage() {
        assertEquals("Test message", apiResponse.getMessage());
        apiResponse.setMessage("New message");
        assertEquals("New message", apiResponse.getMessage());
    }

    @Test
    public void testNullMessage() {
        ApiResponse response = new ApiResponse(true, null);
        assertEquals(null, response.getMessage());
    }

    @Test
    public void testEmptyMessage() {
        ApiResponse response = new ApiResponse(true, "");
        assertEquals("", response.getMessage());
    }

    @Test
    public void testConstructorNullMessage() {
        assertThrows(NullPointerException.class, () -> new ApiResponse(true, null));
    }
}