package com.docencia.tasks.adapters.out.persistence;

import org.springframework.stereotype.Component;

import com.docencia.tasks.adapters.mapper.TaskMapper;
import com.docencia.tasks.domain.model.Task;

import java.util.List;
import java.util.Optional;

/**
 * @author mahoramas
 * @version 1.0.0
 */
@Component
public class TaskPersistenceAdapter implements ITaskPersistenceAdapter {

  private final TaskRepositoryRepository jpaRepo;
  private final TaskMapper mapper;

  /**
   * Constructor para inyección de dependencias.
   *
   * @param jpaRepo Repositorio JPA
   * @param mapper  Mapeador de tareas
   */
  public TaskPersistenceAdapter(TaskRepositoryRepository jpaRepo, TaskMapper mapper) {
    this.jpaRepo = jpaRepo;
    this.mapper = mapper;
  }

  /**
   * Guarda una tarea.
   *
   * @param task La tarea a guardar
   * @return La tarea guardada
   */
  @Override
  public Task save(Task task) {
    TaskJpaEntity saved = jpaRepo.save(mapper.toJpa(task));
    return mapper.toDomain(saved);
  }

  /**
   * Encuentra todas las tareas.
   *
   * @return Lista de tareas
   */
  @Override
  public List<Task> findAll() {
    return jpaRepo.findAll().stream().map(mapper::toDomain).toList();
  }

  /**
   * Encuentra una tarea por ID.
   *
   * @param id El ID de la tarea
   * @return La tarea si existe
   */
  @Override
  public Optional<Task> findById(Long id) {
    return jpaRepo.findById(id).map(mapper::toDomain);
  }

  /**
   * Elimina una tarea por ID.
   *
   * @param id El ID de la tarea
   */
  @Override
  public void deleteById(Long id) {
    jpaRepo.deleteById(id);
  }

  /**
   * Verifica si existe una tarea por ID.
   *
   * @param id El ID de la tarea
   * @return true si existe, false en caso contrario
   */
  @Override
  public boolean existsById(Long id) {
    return jpaRepo.existsById(id);
  }
}
