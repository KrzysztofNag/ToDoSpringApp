package com.example.todoapp.entity.dto;

import com.example.todoapp.entity.TaskStatus;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TaskStatusUpdateDto {
    @NotNull
    private TaskStatus status;
}
