package com.docencia.tasks.adapters.mapper;

import com.docencia.tasks.adapters.in.api.TaskRequest;
import com.docencia.tasks.adapters.in.api.TaskResponse;
import com.docencia.tasks.adapters.out.persistence.TaskJpaEntity;
import com.docencia.tasks.domain.model.Task;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ManualTaskMapperTest {

    private final ManualTaskMapper mapper = new ManualTaskMapper();

    @Test
    void toDomain_fromRequest_shouldMapFields() {
        TaskRequest request = new TaskRequest();
        request.setTitle("Title");
        request.setDescription("Desc");
        request.setCompleted(true);

        Task task = mapper.toDomain(request);

        assertEquals("Title", task.getTitle());
        assertEquals("Desc", task.getDescription());
        assertTrue(task.isCompleted());
    }

    @Test
    void toDomain_fromRequest_shouldHandleNull() {
        assertNull(mapper.toDomain((TaskRequest) null));
    }

    @Test
    void toResponse_shouldMapFields() {
        Task task = new Task(1L, "Title", "Desc", true);

        TaskResponse response = mapper.toResponse(task);

        assertEquals(1L, response.getId());
        assertEquals("Title", response.getTitle());
        assertEquals("Desc", response.getDescription());
        assertTrue(response.isCompleted());
    }

    @Test
    void toResponse_shouldHandleNull() {
        assertNull(mapper.toResponse(null));
    }

    @Test
    void toJpa_shouldMapFields() {
        Task task = new Task(1L, "Title", "Desc", true);

        TaskJpaEntity entity = mapper.toJpa(task);

        assertEquals(1L, entity.getId());
        assertEquals("Title", entity.getTitle());
        assertEquals("Desc", entity.getDescription());
        assertTrue(entity.isCompleted());
    }

    @Test
    void toJpa_shouldHandleNull() {
        assertNull(mapper.toJpa(null));
    }

    @Test
    void toDomain_fromEntity_shouldMapFields() {
        TaskJpaEntity entity = new TaskJpaEntity(1L, "Title", "Desc", true);

        Task task = mapper.toDomain(entity);

        assertEquals(1L, task.getId());
        assertEquals("Title", task.getTitle());
        assertEquals("Desc", task.getDescription());
        assertTrue(task.isCompleted());
    }

    @Test
    void toDomain_fromEntity_shouldHandleNull() {
        assertNull(mapper.toDomain((TaskJpaEntity) null));
    }

    @Test
    void updateDomainFromRequest_shouldUpdateFields() {
        Task task = new Task(1L, "Old Title", "Old Desc", false);
        TaskRequest request = new TaskRequest();
        request.setTitle("New Title");
        request.setDescription("New Desc");
        request.setCompleted(true);

        mapper.updateDomainFromRequest(request, task);

        assertEquals("New Title", task.getTitle());
        assertEquals("New Desc", task.getDescription());
        assertTrue(task.isCompleted());
    }

    @Test
    void updateDomainFromRequest_shouldIgnoreNullsInRequest() {
        Task task = new Task(1L, "Old Title", "Old Desc", false);
        TaskRequest request = new TaskRequest();

        mapper.updateDomainFromRequest(request, task);

        assertEquals("Old Title", task.getTitle());
        assertEquals("Old Desc", task.getDescription());
        assertFalse(task.isCompleted());
    }

    @Test
    void updateDomainFromRequest_shouldHandleNullRequest() {
        Task task = new Task(1L, "Title", "Desc", false);
        mapper.updateDomainFromRequest(null, task);
        assertEquals("Title", task.getTitle());
    }
}
