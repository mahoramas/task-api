package com.docencia.tasks.adapters.out.persistence;

import org.junit.jupiter.api.Test;

import com.docencia.tasks.adapters.mapper.TaskMapper;
import com.docencia.tasks.domain.model.Task;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class TaskPersistenceAdapterTest {

  @Test
  void findAllMapsEntitiesToDomainTest() {
    TaskRepositoryRepository jpaRepo = mock(TaskRepositoryRepository.class);
    TaskMapper mapper = mock(TaskMapper.class);

    TaskPersistenceAdapter adapter = new TaskPersistenceAdapter(jpaRepo, mapper);

    TaskJpaEntity e = new TaskJpaEntity(1L, "t", "d", false);
    when(jpaRepo.findAll()).thenReturn(List.of(e));

    Task task = new Task(1L, "t", "d", false);
    when(mapper.toDomain(e)).thenReturn(task);

    List<Task> result = adapter.findAll();

    assertEquals(1, result.size());
    verify(jpaRepo).findAll();
    verify(mapper).toDomain(e);
  }

  @Test
  void findByIdMapsOptionalTest() {
    TaskRepositoryRepository jpaRepo = mock(TaskRepositoryRepository.class);
    TaskMapper mapper = mock(TaskMapper.class);
    TaskPersistenceAdapter adapter = new TaskPersistenceAdapter(jpaRepo, mapper);

    TaskJpaEntity taskEntity = new TaskJpaEntity(1L, "t", "d", false);
    when(jpaRepo.findById(1L)).thenReturn(Optional.of(taskEntity));
    when(mapper.toDomain(taskEntity)).thenReturn(new Task(1L, "t", "d", false));

    assertTrue(adapter.findById(1L).isPresent());
    verify(jpaRepo).findById(1L);
  }

  @Test
  void save_shouldMapAndSave() {
    TaskRepositoryRepository jpaRepo = mock(TaskRepositoryRepository.class);
    TaskMapper mapper = mock(TaskMapper.class);
    TaskPersistenceAdapter adapter = new TaskPersistenceAdapter(jpaRepo, mapper);

    Task task = new Task(null, "t", "d", false);
    TaskJpaEntity entity = new TaskJpaEntity(null, "t", "d", false);
    TaskJpaEntity savedEntity = new TaskJpaEntity(1L, "t", "d", false);
    Task savedTask = new Task(1L, "t", "d", false);

    when(mapper.toJpa(task)).thenReturn(entity);
    when(jpaRepo.save(entity)).thenReturn(savedEntity);
    when(mapper.toDomain(savedEntity)).thenReturn(savedTask);

    Task result = adapter.save(task);

    assertEquals(1L, result.getId());
    verify(jpaRepo).save(entity);
  }

  @Test
  void deleteById_shouldCallRepo() {
    TaskRepositoryRepository jpaRepo = mock(TaskRepositoryRepository.class);
    TaskMapper mapper = mock(TaskMapper.class);
    TaskPersistenceAdapter adapter = new TaskPersistenceAdapter(jpaRepo, mapper);

    adapter.deleteById(1L);

    verify(jpaRepo).deleteById(1L);
  }

  @Test
  void existsById_shouldCallRepo() {
    TaskRepositoryRepository jpaRepo = mock(TaskRepositoryRepository.class);
    TaskMapper mapper = mock(TaskMapper.class);
    TaskPersistenceAdapter adapter = new TaskPersistenceAdapter(jpaRepo, mapper);

    when(jpaRepo.existsById(1L)).thenReturn(true);
    assertTrue(adapter.existsById(1L));

    when(jpaRepo.existsById(2L)).thenReturn(false);
    assertFalse(adapter.existsById(2L));
  }
}
