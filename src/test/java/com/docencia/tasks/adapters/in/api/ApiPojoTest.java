package com.docencia.tasks.adapters.in.api;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ApiPojoTest {

    @Test
    void testLoginRequest() {
        LoginRequest req = new LoginRequest("user", "pass");
        assertEquals("user", req.username());
        assertEquals("pass", req.password());

        LoginRequest req2 = new LoginRequest("user", "pass");
        assertEquals(req, req2);
        assertEquals(req.hashCode(), req2.hashCode());
        assertNotNull(req.toString());
    }

    @Test
    void testTokenResponse() {
        TokenResponse res = new TokenResponse("token");
        assertEquals("token", res.token());

        TokenResponse res2 = new TokenResponse("token");
        assertEquals(res, res2);
        assertEquals(res.hashCode(), res2.hashCode());
        assertNotNull(res.toString());
    }
}
