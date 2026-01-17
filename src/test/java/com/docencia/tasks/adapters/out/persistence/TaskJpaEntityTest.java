package com.docencia.tasks.adapters.out.persistence;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;

class TaskJpaEntityTest {

    TaskJpaEntity jpaEntity = null;
    private final String DESCRIPCION = "Descripcion";
    private final long ID_INICIAL = 1l;
    private final String TITULO = "Titulo";

    @BeforeEach
    void setUp() {
        jpaEntity = new TaskJpaEntity();
    }

    @Test
    @Order(1)
    void jpaEntityNotNullTest() {
        Assertions.assertNotNull(jpaEntity, "el valor no puede ser nulo");
    }

    @Test
    @Order(2)
    void jpaEntityGetsSetsTest() {
        jpaEntity.setCompleted(true);
        jpaEntity.setDescription(DESCRIPCION);
        jpaEntity.setId(ID_INICIAL);
        jpaEntity.setTitle(TITULO);

        Assertions.assertTrue(jpaEntity.isCompleted());
        Assertions.assertEquals(DESCRIPCION, jpaEntity.getDescription());
        Assertions.assertEquals(ID_INICIAL, jpaEntity.getId());
        Assertions.assertEquals(TITULO, jpaEntity.getTitle());
    }

    @Test
    @Order(3)
    void jpaEntityConstructorTest() {
        TaskJpaEntity entity = new TaskJpaEntity(1L, "Title", "Desc", true);
        Assertions.assertEquals(1L, entity.getId());
        Assertions.assertEquals("Title", entity.getTitle());
        Assertions.assertEquals("Desc", entity.getDescription());
        Assertions.assertTrue(entity.isCompleted());
    }
}
