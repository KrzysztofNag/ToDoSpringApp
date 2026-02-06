package com.example.todoapp.repository;

import com.example.todoapp.entity.Task;
import com.example.todoapp.entity.TaskStatus;
import com.example.todoapp.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface TaskRepository extends JpaRepository<Task,Long> {
    Page<Task> findByStatus(TaskStatus status, Pageable pageable);

    Page<Task> findByOwner(User user, Pageable pageable);

    Optional<Task> findByIdAndOwnerId(Long taskId, Long userId);

    Page <Task> findByOwnerAndStatus(User user, TaskStatus taskStatus, Pageable pageable);

}
