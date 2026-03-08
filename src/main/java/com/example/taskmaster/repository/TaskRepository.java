package com.example.taskmaster.repository;

import com.example.taskmaster.enitity.Task;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {

    List<Task> findByAssignedToId(Long userId);

    List<Task> findByStatus(String status);

    List<Task> findByTitleContaining(String keyword);
}