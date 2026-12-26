package com.varunsambanni.issuetracker.repository;

import com.varunsambanni.issuetracker.entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface TaskRepository extends JpaRepository<Task, Long> {
    Page<Task> findAllByProject_Id(Long projectId, Pageable pageable) ;
    Optional<Task> findByIdAndProject_Id(Long taskId, Long projectId);

}

