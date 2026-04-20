package com.distributedjobsystem.taskmanagementsystem.dto;

import com.distributedjobsystem.taskmanagementsystem.model.Status;
import com.distributedjobsystem.taskmanagementsystem.model.Task;

public class TaskMapper {
    public static Task convertToEntity(TaskRequestDTO dto){
        Task task = new Task();
        task.setTitle(dto.getTitle());
        task.setDescription((dto.getDescription()));
        task.setStatus(Status.TODO);
        return task;
    }

    public static TaskResponseDTO convertToDto(Task task){
        TaskResponseDTO dto = new TaskResponseDTO();

        dto.setId(task.getId());
        dto.setTitle(task.getTitle());
        dto.setDescription(task.getDescription());
//        dto.setStatus(Status.IN_PROGRESS);
        return dto;

    }
}
