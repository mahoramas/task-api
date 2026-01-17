package com.docencia.tasks.domain.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TaskTest {
    @Test
    void testTask() {
        Task task = new Task(1L, "Title", "Desc", true);
        assertEquals(1L, task.getId());
        assertEquals("Title", task.getTitle());
        assertEquals("Desc", task.getDescription());
        assertTrue(task.isCompleted());

        task.setId(2L);
        task.setTitle("Title2");
        task.setDescription("Desc2");
        task.setCompleted(false);

        assertEquals(2L, task.getId());
        assertEquals("Title2", task.getTitle());
        assertEquals("Desc2", task.getDescription());
        assertFalse(task.isCompleted());

        Task empty = new Task();
        assertNull(empty.getId());
    }
}
