package com.docencia.tasks.adapters.in.api;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TaskRequestTest {

    @Test
    void testConstructorsAndAccessors() {
        TaskRequest request = new TaskRequest();
        request.setTitle("Title");
        request.setDescription("Desc");
        request.setCompleted(true);

        assertEquals("Title", request.getTitle());
        assertEquals("Desc", request.getDescription());
        assertTrue(request.getCompleted());
    }
}
