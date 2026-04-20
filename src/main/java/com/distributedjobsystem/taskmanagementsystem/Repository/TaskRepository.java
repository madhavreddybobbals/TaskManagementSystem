package com.distributedjobsystem.taskmanagementsystem.Repository;

import com.distributedjobsystem.taskmanagementsystem.model.Status;
import com.distributedjobsystem.taskmanagementsystem.model.Task;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository

public interface TaskRepository extends JpaRepository<Task,Long> {
    Page<Task> findByStatus(Status status, Pageable pageable);
}
