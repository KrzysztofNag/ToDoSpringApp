package com.example.todoapp.controller;

import com.example.todoapp.entity.TaskStatus;
import com.example.todoapp.entity.dto.TaskResponse;
import com.example.todoapp.service.AuthService;
import com.example.todoapp.service.TaskService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin/users")
@PreAuthorize("hasRole('ADMIN')")
public class AdminController {

    private final TaskService taskService;
    private final AuthService authService;

    public AdminController(TaskService taskService, AuthService authService) {
        this.taskService = taskService;
        this.authService = authService;
    }

    @GetMapping("/tasks")
    public ResponseEntity<Page<TaskResponse>> listTasks(
            @RequestParam(required = false) TaskStatus status,
            @PageableDefault(size = 10, sort = "createdDate", direction = Sort.Direction.DESC)
            Pageable pageable) {
        return ResponseEntity.ok(taskService.getAllTasks(status, pageable));
    }

    @GetMapping("/{userId}/tasks")
    public ResponseEntity<Page<TaskResponse>> listTasksPerUser(
            @PathVariable Long userId,
            @RequestParam(required = false) TaskStatus status,
            @PageableDefault(size = 10, sort = "createdDate", direction = Sort.Direction.DESC) Pageable pageable) {
        return ResponseEntity.ok(taskService.getAllUserTasks(userId, status, pageable));
    }

    @PatchMapping("/{id}/disable")
    public ResponseEntity<Void> disableUser(@PathVariable Long id){
        authService.disableUser(id);
        return ResponseEntity.noContent().build();
    }


}
