package com.milan.Oauth;

import com.milan.Oauth.entity.User;
import com.milan.Oauth.service.JwtService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.util.ReflectionTestUtils;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.mock;

@ExtendWith(MockitoExtension.class)
class JwtServiceTest {

    @InjectMocks
    private JwtService jwtService;

    // Use a key at least 32 characters long for HS256 compliance
    private final String testSecret = "my_super_secret_key_that_is_at_least_32_characters_long";

    @BeforeEach
    void setUp() {
        // Manually inject the @Value field since we aren't loading the full Spring Context
        ReflectionTestUtils.setField(jwtService, "jwtSecretKey", testSecret);
    }

    @Test
    void testGenerateAndParseToken() {
        // 1. Arrange: Mock the user
        User mockUser = mock(User.class);
        when(mockUser.getUsername()).thenReturn("milan_test");
        when(mockUser.getId()).thenReturn(837483784L);

        // 2. Act: Generate a token
        String token = jwtService.generateToken(mockUser);

        // 3. Assert: Ensure token is created
        assertNotNull(token);
        assertFalse(token.isEmpty());

        // 4. Act: Parse the ID back from the token
        Long extractedId = jwtService.getUserIdFromToken(token);
        System.out.println("Id:"+extractedId);

        // 5. Assert: Verify the ID matches
        assertEquals(123L, extractedId);
    }
}