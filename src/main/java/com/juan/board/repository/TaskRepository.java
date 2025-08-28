package com.juan.board.repository;

import com.juan.board.domain.Status;
import com.juan.board.domain.Task;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;

public interface TaskRepository extends JpaRepository<Task, Long> {

    Page<Task> findByStatus(Status status, Pageable pageable);

    @Query("select t from Task t " +
           "where (:q is null or lower(t.title) like lower(concat('%', :q, '%')) or lower(t.description) like lower(concat('%', :q, '%'))) " +
           "and (:status is null or t.status = :status) " +
           "and (:dueFrom is null or t.dueDate >= :dueFrom) " +
           "and (:dueTo is null or t.dueDate <= :dueTo)")
    Page<Task> search(@Param("q") String q,
                      @Param("status") Status status,
                      @Param("dueFrom") LocalDate dueFrom,
                      @Param("dueTo") LocalDate dueTo,
                      Pageable pageable);
}
