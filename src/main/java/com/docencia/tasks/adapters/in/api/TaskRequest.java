package com.docencia.tasks.adapters.in.api;

/**
 * @author mahoramas
 * @version 1.0.0
 */
public class TaskRequest {
  private String title;
  private String description;
  private Boolean completed;

  /**
   * Constructor por defecto.
   */
  public TaskRequest() {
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
   * Obtiene el estado de completado.
   *
   * @return El estado de completado
   */
  public Boolean getCompleted() {
    return completed;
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
  public void setCompleted(Boolean completed) {
    this.completed = completed;
  }
}
