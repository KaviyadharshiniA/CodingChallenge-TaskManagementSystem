package com.example.task.mapper;

import com.example.task.dto.TaskDTO;
import com.example.task.dto.TaskResponseDTO;
import com.example.task.entity.Task;

public class TaskMapper {

    public static Task toEntity(TaskDTO dto) {

        Task task = new Task();

        task.setTitle(dto.getTitle());
        task.setDescription(dto.getDescription());
        task.setDueDate(dto.getDueDate());
        task.setPriority(dto.getPriority());
        task.setStatus(dto.getStatus());
        return task;
    }

    public static TaskResponseDTO toDTO(Task task) {

        TaskResponseDTO dto = new TaskResponseDTO();

        dto.setId(task.getId());
        dto.setTitle(task.getTitle());
        dto.setDescription(task.getDescription());
        dto.setDueDate(task.getDueDate());
        task.setPriority(dto.getPriority());
        task.setStatus(dto.getStatus());

        return dto;
    }

}
