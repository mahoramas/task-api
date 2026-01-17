package com.docencia.tasks.business;

import org.springframework.stereotype.Service;

import com.docencia.tasks.adapters.out.persistence.ITaskPersistenceAdapter;
import com.docencia.tasks.domain.model.Task;

import java.util.List;
import java.util.Optional;

/**
 * @author mahoramas
 * @version 1.0.0
 */
@Service
public class TaskService implements ITaskService {

  private final ITaskPersistenceAdapter repo;

  /**
   * Constructor para inyección de dependencias.
   *
   * @param repo Adaptador de persistencia
   */
  public TaskService(ITaskPersistenceAdapter repo) {
    this.repo = repo;
  }

  /**
   * Crea una nueva tarea.
   *
   * @param task La tarea a crear
   * @return La tarea creada
   */
  public Task create(Task task) {
    // Aseguramos alta nueva
    task.setId(null);
    return repo.save(task);
  }

  /**
   * Obtiene todas las tareas.
   *
   * @return Lista de tareas
   */
  public List<Task> getAll() {
    return repo.findAll();
  }

  /**
   * Obtiene una tarea por ID.
   *
   * @param id El ID de la tarea
   * @return La tarea si existe
   */
  public Optional<Task> getById(Long id) {
    return repo.findById(id);
  }

  /**
   * Actualiza una tarea existente.
   *
   * @param id    El ID de la tarea
   * @param patch Los datos a actualizar
   * @return La tarea actualizada si existe
   */
  public Optional<Task> update(Long id, Task patch) {
    return repo.findById(id).map(existing -> {
      if (patch.getTitle() != null)
        existing.setTitle(patch.getTitle());
      if (patch.getDescription() != null)
        existing.setDescription(patch.getDescription());
      // En esta implementación, completed siempre se actualiza con el valor de patch
      existing.setCompleted(patch.isCompleted());
      return repo.save(existing);
    });
  }

  /**
   * Elimina una tarea por ID.
   *
   * @param id El ID de la tarea
   * @return true si se eliminó, false si no existía
   */
  public boolean delete(Long id) {
    if (!repo.existsById(id))
      return false;
    repo.deleteById(id);
    return true;
  }
}
