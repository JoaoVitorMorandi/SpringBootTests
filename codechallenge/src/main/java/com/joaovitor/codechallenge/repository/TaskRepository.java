package com.joaovitor.codechallenge.repository;

import com.joaovitor.codechallenge.entity.Task;
import com.joaovitor.codechallenge.enums.TaskStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {

    @Query("SELECT t FROM Task t WHERE t.status=:status ORDER BY t.createdAt DESC")
    List<Task> findAllTasksByStatus(@Param("status") TaskStatus status);

    List<Task> findAllByUserId(Long id);

    @Query("""
    SELECT t FROM Task t
    WHERE (:status IS NULL OR t.status = :status)
    AND (:title IS NULL OR LOWER(t.title) LIKE LOWER(CONCAT('%', :title, '%')))
""")
    Page<Task> searchTask(@Param("status") TaskStatus status, @Param("title") String title, Pageable pageable);
}
