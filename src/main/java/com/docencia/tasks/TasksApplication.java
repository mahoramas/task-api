package com.docencia.tasks;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class TasksApplication {
  /**
   * Método principal para ejecutar la aplicación.
   *
   * @param args Argumentos de línea de comandos
   */
  public static void main(String[] args) {
    SpringApplication.run(TasksApplication.class, args);
  }

  @org.springframework.context.annotation.Bean
  public com.docencia.tasks.adapters.mapper.TaskMapper taskMapper() {
    return new com.docencia.tasks.adapters.mapper.ManualTaskMapper();
  }
}
