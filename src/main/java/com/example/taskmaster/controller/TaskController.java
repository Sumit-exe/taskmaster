package com.example.taskmaster.controller;

import com.example.taskmaster.dto.TaskRequest;
import com.example.taskmaster.enitity.Task;
import com.example.taskmaster.service.TaskService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tasks")
@RequiredArgsConstructor
public class TaskController {

    private final TaskService taskService;

    @PostMapping
    public ResponseEntity<Task> createTask(@RequestBody TaskRequest request) {

        return ResponseEntity.ok(taskService.createTask(request));
    }

    @GetMapping("/user/{id}")
    public List<Task> getUserTasks(@PathVariable Long id) {

        return taskService.getTasksByUser(id);
    }


    @GetMapping("/tasks/{id}/assign/{userId}")
    public Task assignTasks(@PathVariable Long id,@PathVariable Long userId) {

        return taskService.assignTask(id,userId);
    }

    @GetMapping("/search")
    public List<Task> search(@RequestParam String keyword) {

        return taskService.searchTasks(keyword);
    }
}