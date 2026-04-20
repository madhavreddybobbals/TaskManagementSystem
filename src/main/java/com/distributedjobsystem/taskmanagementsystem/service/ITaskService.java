package com.distributedjobsystem.taskmanagementsystem.service;

import ch.qos.logback.core.status.Status;
import com.distributedjobsystem.taskmanagementsystem.dto.TaskRequestDTO;
import com.distributedjobsystem.taskmanagementsystem.dto.TaskResponseDTO;
import com.distributedjobsystem.taskmanagementsystem.model.Task;
import org.springframework.data.domain.Page;

import java.util.List;

public interface ITaskService {
//    public Task createTask(Task task);

    public TaskResponseDTO createTask(TaskRequestDTO request);

//    public List<Task> getAllTasks();

    public List<TaskResponseDTO> getAllTasks() ;

//    public Task getTask(Long id);

    public TaskResponseDTO getTask(Long id)  ;

//    public Task updateStatus(Long id, Status status);

    public TaskResponseDTO updateStatus(Long id, Status status);

    public void deleteTask(Long id);

    public Page<TaskResponseDTO> getAllTasks(int page, int size);
}

