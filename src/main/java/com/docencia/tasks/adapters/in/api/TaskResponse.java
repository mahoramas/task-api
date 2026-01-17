package com.docencia.tasks.adapters.in.api;

/**
 * @author mahoramas
 * @version 1.0.0
 */
public class TaskResponse {
  private Long id;
  private String title;
  private String description;
  private boolean completed;

  /**
   * Constructor por defecto.
   */
  public TaskResponse() {
  }

  /**
   * Constructor con parámetros.
   *
   * @param id          El ID
   * @param title       El título
   * @param description La descripción
   * @param completed   El estado de completado
   */
  public TaskResponse(Long id, String title, String description, boolean completed) {
    this.id = id;
    this.title = title;
    this.description = description;
    this.completed = completed;
  }

  /**
   * Obtiene el ID.
   *
   * @return El ID
   */
  public Long getId() {
    return id;
  }

  /**
   * Obtiene el título.
   *
   * @return El título
   */
  public String getTitle() {
    return title;
  }

  /**
   * Obtiene la descripción.
   *
   * @return La descripción
   */
  public String getDescription() {
    return description;
  }

  /**
   * Verifica si está completada.
   *
   * @return true si está completada, false en caso contrario
   */
  public boolean isCompleted() {
    return completed;
  }

  /**
   * Establece el ID.
   *
   * @param id El ID a establecer
   */
  public void setId(Long id) {
    this.id = id;
  }

  /**
   * Establece el título.
   *
   * @param title El título a establecer
   */
  public void setTitle(String title) {
    this.title = title;
  }

  /**
   * Establece la descripción.
   *
   * @param description La descripción a establecer
   */
  public void setDescription(String description) {
    this.description = description;
  }

  /**
   * Establece el estado de completado.
   *
   * @param completed El estado de completado a establecer
   */
  public void setCompleted(boolean completed) {
    this.completed = completed;
  }
}
