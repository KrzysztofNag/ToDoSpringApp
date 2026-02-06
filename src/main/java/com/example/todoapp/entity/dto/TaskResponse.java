package com.example.todoapp.entity.dto;

import com.example.todoapp.entity.Importance;
import com.example.todoapp.entity.TaskStatus;
import com.example.todoapp.entity.Urgency;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
@AllArgsConstructor
public class TaskResponse {
    private Long id;
    private String taskTitle;
    private TaskStatus status;
    private LocalDateTime createdDate;
    private Urgency urgency;
    private Importance importance;
}
