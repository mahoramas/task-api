package com.docencia.tasks.adapters.mapper;

import com.docencia.tasks.adapters.in.api.TaskRequest;
import com.docencia.tasks.adapters.in.api.TaskResponse;
import com.docencia.tasks.adapters.out.persistence.TaskJpaEntity;
import com.docencia.tasks.domain.model.Task;
/**
 * @author mahoramas
 * @version 1.0.0
 */
public class ManualTaskMapper implements TaskMapper {

    /**
     * Mapea TaskRequest al modelo de dominio Task.
     *
     * @param request El DTO de petición
     * @return El modelo de dominio
     */
    @Override
    public Task toDomain(TaskRequest request) {
        if (request == null) {
            return null;
        }

        Task task = new Task();

        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        if (request.getCompleted() != null) {
            task.setCompleted(request.getCompleted());
        }

        return task;
    }

    /**
     * Mapea el modelo de dominio Task a TaskResponse.
     *
     * @param task El modelo de dominio
     * @return El DTO de respuesta
     */
    @Override
    public TaskResponse toResponse(Task task) {
        if (task == null) {
            return null;
        }

        TaskResponse taskResponse = new TaskResponse();

        taskResponse.setId(task.getId());
        taskResponse.setTitle(task.getTitle());
        taskResponse.setDescription(task.getDescription());
        taskResponse.setCompleted(task.isCompleted());

        return taskResponse;
    }

    /**
     * Mapea el modelo de dominio Task a la entidad JPA.
     *
     * @param task El modelo de dominio
     * @return La entidad JPA
     */
    @Override
    public TaskJpaEntity toJpa(Task task) {
        if (task == null) {
            return null;
        }

        TaskJpaEntity taskJpaEntity = new TaskJpaEntity();

        taskJpaEntity.setId(task.getId());
        taskJpaEntity.setTitle(task.getTitle());
        taskJpaEntity.setDescription(task.getDescription());
        taskJpaEntity.setCompleted(task.isCompleted());

        return taskJpaEntity;
    }

    /**
     * Mapea la entidad JPA al modelo de dominio Task.
     *
     * @param entity La entidad JPA
     * @return El modelo de dominio
     */
    @Override
    public Task toDomain(TaskJpaEntity entity) {
        if (entity == null) {
            return null;
        }

        Task task = new Task();

        task.setId(entity.getId());
        task.setTitle(entity.getTitle());
        task.setDescription(entity.getDescription());
        task.setCompleted(entity.isCompleted());

        return task;
    }

    /**
     * Actualiza el modelo de dominio desde la petición.
     *
     * @param request El DTO de petición
     * @param task    El modelo de dominio a actualizar
     */
    @Override
    public void updateDomainFromRequest(TaskRequest request, Task task) {
        if (request == null) {
            return;
        }

        if (request.getTitle() != null) {
            task.setTitle(request.getTitle());
        }
        if (request.getDescription() != null) {
            task.setDescription(request.getDescription());
        }
        if (request.getCompleted() != null) {
            task.setCompleted(request.getCompleted());
        }
    }
}
