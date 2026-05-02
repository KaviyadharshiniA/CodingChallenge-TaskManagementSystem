package com.example.task.service;

import java.util.List;

import com.example.task.dto.TaskDTO;
import com.example.task.dto.TaskResponseDTO;

public interface TaskService {

    TaskResponseDTO createTask(TaskDTO taskDTO);

    TaskResponseDTO getTaskById(Long id);

    List<TaskResponseDTO> getAllTasks();

    TaskResponseDTO updateTask(Long id, TaskDTO taskDTO);

    String deleteTask(Long id);
}
