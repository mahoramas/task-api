package com.docencia.tasks.adapters.mapper;

import org.mapstruct.*;

import com.docencia.tasks.adapters.in.api.TaskRequest;
import com.docencia.tasks.adapters.in.api.TaskResponse;
import com.docencia.tasks.adapters.out.persistence.TaskJpaEntity;
import com.docencia.tasks.domain.model.Task;

/**
 * @author mahoramas
 * @version 1.0.0
 */
// @Mapper(componentModel = "spring")
public interface TaskMapper {

  /**
   * Mapea TaskRequest al modelo de dominio Task.
   *
   * @param request El DTO de petición
   * @return El modelo de dominio
   */
  Task toDomain(TaskRequest request);

  TaskResponse toResponse(Task task);

  TaskJpaEntity toJpa(Task task);

  /**
   * Mapea la entidad JPA al modelo de dominio Task.
   *
   * @param entity La entidad JPA
   * @return El modelo de dominio
   */
  Task toDomain(TaskJpaEntity entity);

  @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
  void updateDomainFromRequest(TaskRequest request, @MappingTarget Task task);
}
