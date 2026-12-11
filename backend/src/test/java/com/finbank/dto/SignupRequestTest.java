package com.finbank.dto;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class SignupRequestTest {
    private final ObjectMapper objectMapper = new ObjectMapper();

    @Test
    void acceptsEmailAliasesAndTrimsEmail() throws Exception {
        SignupRequest request = objectMapper.readValue(
                """
                {
                  "name": "User",
                  "emailAddress": " USER@example.com ",
                  "password": "password"
                }
                """,
                SignupRequest.class);

        assertEquals("USER@example.com", request.email());
    }
}
