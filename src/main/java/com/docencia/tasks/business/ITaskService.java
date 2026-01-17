package com.docencia.tasks.business;

import java.util.List;
import java.util.Optional;

import com.docencia.tasks.domain.model.Task;

/**
 * @author mahoramas
 * @version 1.0.0
 */
public interface ITaskService {
  /**
   * Crea una nueva tarea.
   *
   * @param task La tarea a crear
   * @return La tarea creada
   */
  Task create(Task task);

  /**
   * Obtiene todas las tareas.
   *
   * @return Lista de tareas
   */
  List<Task> getAll();

  /**
   * Obtiene una tarea por ID.
   *
   * @param id El ID de la tarea
   * @return La tarea si existe
   */
  Optional<Task> getById(Long id);

  /**
   * Actualiza una tarea existente.
   *
   * @param id    El ID de la tarea
   * @param patch Los datos a actualizar
   * @return La tarea actualizada si existe
   */
  Optional<Task> update(Long id, Task patch);

  /**
   * Elimina una tarea por ID.
   *
   * @param id El ID de la tarea
   * @return true si se eliminó, false si no existía
   */
  boolean delete(Long id);
}
