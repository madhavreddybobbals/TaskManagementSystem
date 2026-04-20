package com.distributedjobsystem.taskmanagementsystem.service;

//import ch.qos.logback.core.status.Status;
import com.distributedjobsystem.taskmanagementsystem.Repository.TaskRepository;
import com.distributedjobsystem.taskmanagementsystem.dto.TaskMapper;
import com.distributedjobsystem.taskmanagementsystem.dto.TaskRequestDTO;
import com.distributedjobsystem.taskmanagementsystem.dto.TaskResponseDTO;
import com.distributedjobsystem.taskmanagementsystem.model.Task;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import com.distributedjobsystem.taskmanagementsystem.model.Status;



import java.util.List;

import static com.distributedjobsystem.taskmanagementsystem.model.Status.COMPLETED;

@Service
public class TaskService implements ITaskService{

    private final TaskRepository taskRepository;

    public TaskService (TaskRepository taskRepository){
        this.taskRepository =taskRepository;
    }
/*
    @Override
    public Task createTask(Task task) {
        task.setStatus(Status.TODO);
        return taskRepository.save(task);
    }

    @Override
    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    @Override
    public Task getTask(Long id) {
      return taskRepository.findById(id).orElseThrow(()->new RuntimeException("TaskNotFound"));
    }

    @Override
    public Task updateStatus(Long id, ch.qos.logback.core.status.Status status) {
        Task task = getTask(id);
        task.setStatus(COMPLETED);
        return taskRepository.save(task);
    }


 */

    @Override
    public TaskResponseDTO createTask(TaskRequestDTO request) {
       Task task = TaskMapper.convertToEntity(request);
       return TaskMapper.convertToDto(taskRepository.save(task));
    }

    @Override
    public List<TaskResponseDTO> getAllTasks() {
        return taskRepository.findAll()
                .stream()
                .map(TaskMapper::convertToDto)
                .toList();
    }

    @Override
    public TaskResponseDTO getTask(Long id) {
      Task task =  taskRepository.findById(id).orElseThrow(()->new RuntimeException("Invalid id"));
        return TaskMapper.convertToDto(task);
    }

    @Override
    public TaskResponseDTO updateStatus(Long id, ch.qos.logback.core.status.Status status) {
        Task task = taskRepository.findById(id).orElseThrow(()-> new RuntimeException("innvalid task"));
//        task.setStatus(Status);
        return TaskMapper.convertToDto(taskRepository.save(task));
    }

    @Override
    public void deleteTask(Long id) {
        taskRepository.deleteById(id);
    }

    @Override
    public Page<TaskResponseDTO> getAllTasks(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);

        Page<Task> taskPage = taskRepository.findAll(pageable);
        return taskPage.map(TaskMapper::convertToDto);
    }
    public Page<TaskResponseDTO> getByStatus(Status status, int page, int size){
        Pageable pageable = PageRequest.of(page,size);
        return taskRepository.findByStatus(status,pageable).map(TaskMapper::convertToDto);
    }
}
