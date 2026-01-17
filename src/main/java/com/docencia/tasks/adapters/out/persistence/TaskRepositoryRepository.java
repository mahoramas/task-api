package com.docencia.tasks.adapters.out.persistence;

import org.springframework.data.jpa.repository.JpaRepository;

/**
 * @author mahoramas
 * @version 1.0.0
 */
public interface TaskRepositoryRepository extends JpaRepository<TaskJpaEntity, Long> {
}
