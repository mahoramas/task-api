package com.docencia.tasks.adapters.out.persistence;

import java.util.List;
import java.util.Optional;

import com.docencia.tasks.domain.model.Task;

/**
 * @author mahoramas
 * @version 1.0.0
 */
public interface ITaskPersistenceAdapter {
  /**
   * Guarda una tarea.
   *
   * @param task La tarea a guardar
   * @return La tarea guardada
   */
  Task save(Task task);

  /**
   * Encuentra todas las tareas.
   *
   * @return Lista de tareas
   */
  List<Task> findAll();

  /**
   * Encuentra una tarea por ID.
   *
   * @param id El ID de la tarea
   * @return La tarea si existe
   */
  Optional<Task> findById(Long id);

  /**
   * Elimina una tarea por ID.
   *
   * @param id El ID de la tarea
   */
  void deleteById(Long id);

  /**
   * Verifica si existe una tarea por ID.
   *
   * @param id El ID de la tarea
   * @return true si existe, false en caso contrario
   */
  boolean existsById(Long id);
}
