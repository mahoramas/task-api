package com.docencia.tasks.adapters.in.api;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TaskResponseTest {

    @Test
    void testConstructorsAndAccessors() {
        TaskResponse response = new TaskResponse();
        response.setId(1L);
        response.setTitle("Title");
        response.setDescription("Desc");
        response.setCompleted(true);

        assertEquals(1L, response.getId());
        assertEquals("Title", response.getTitle());
        assertEquals("Desc", response.getDescription());
        assertTrue(response.isCompleted());

        TaskResponse responseAllArgs = new TaskResponse(2L, "Title2", "Desc2", false);
        assertEquals(2L, responseAllArgs.getId());
        assertEquals("Title2", responseAllArgs.getTitle());
        assertEquals("Desc2", responseAllArgs.getDescription());
        assertFalse(responseAllArgs.isCompleted());
    }
}
