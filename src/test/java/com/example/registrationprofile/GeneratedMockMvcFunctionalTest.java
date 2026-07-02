import com.example.registrationprofile.dto.ApiResponse;
import com.example.registrationprofile.dto.LoginRequest;
import com.example.registrationprofile.dto.UserProfileResponse;
import com.example.registrationprofile.entity.User;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

import java.io.IOException;
import java.time.LocalDate;
import java.util.UUID;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
public class GeneratedMockMvcFunctionalTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    private String email;
    private String password;
    private String name;
    private String dob;

    @BeforeEach
    void setup() {
        email = "functional_test_" + System.currentTimeMillis() + "@example.com";
        password = "password123";
        name = "John Doe";
        dob = "1990-01-01";
    }

    @Test
    void testRegister() throws Exception {
        MockMultipartFile image = new MockMultipartFile("image", "image.jpg", "image/jpeg", "image data".getBytes());
        mockMvc.perform(MockMvcRequestBuilders.multipart("/api/users/register")
                .file(image)
                .param("name", name)
                .param("email", email)
                .param("password", password)
                .param("dob", dob))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.message").value("User registered successfully"));
    }

    @Test
    void testRegisterInvalidInput() throws Exception {
        mockMvc.perform(MockMvcRequestBuilders.multipart("/api/users/register")
                .param("name", "")
                .param("email", email)
                .param("password", password)
                .param("dob", dob))
                .andExpect(status().isBadRequest());
    }

    @Test
    void testLogin() throws Exception {
        testRegister();
        LoginRequest request = new LoginRequest();
        request.setEmail(email);
        request.setPassword(password);
        mockMvc.perform(MockMvcRequestBuilders.post("/api/users/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.email").value(email));
    }

    @Test
    void testLoginInvalidInput() throws Exception {
        testRegister();
        LoginRequest request = new LoginRequest();
        request.setEmail(email);
        request.setPassword("wrongpassword");
        mockMvc.perform(MockMvcRequestBuilders.post("/api/users/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isUnauthorized());
    }

    @Test
    void testGetProfile() throws Exception {
        testRegister();
        mockMvc.perform(MockMvcRequestBuilders.get("/api/users/profile/" + email))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.email").value(email));
    }

    @Test
    void testGetColleagues() throws Exception {
        testRegister();
        mockMvc.perform(MockMvcRequestBuilders.get("/api/users/colleagues/" + email))
                .andExpect(status().isOk());
    }
}