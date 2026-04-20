package com.distributedjobsystem.taskmanagementsystem.controller;

import com.distributedjobsystem.taskmanagementsystem.dto.TaskRequestDTO;
import com.distributedjobsystem.taskmanagementsystem.dto.TaskResponseDTO;
import com.distributedjobsystem.taskmanagementsystem.model.Status;
import com.distributedjobsystem.taskmanagementsystem.model.Task;
import com.distributedjobsystem.taskmanagementsystem.service.TaskService;
import org.springframework.boot.info.SslInfo;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tasks")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;

    }


    @PostMapping
    public TaskResponseDTO create(@RequestBody TaskRequestDTO task) {
        return taskService.createTask(task);
    }

    @GetMapping

    public List<TaskResponseDTO> getAll(){
        return taskService.getAllTasks();
    }

    @GetMapping("/{id}")

    public TaskResponseDTO getById(@PathVariable Long id){
        return taskService.getTask(id);
    }
//    @PutMapping("/{id}/status")
//    public Task updateStatus(@PathVariable Long id, @RequestParam SslInfo.CertificateValidityInfo.Status status) {
//        return taskService.updateStatus(id, Status);
//    }
@DeleteMapping("/{id}")
public void delete(@PathVariable Long id) {
    taskService.deleteTask(id);
}

@GetMapping
    public Page<TaskResponseDTO> getAll(@RequestParam(defaultValue = "0") int page,
                                        @RequestParam(defaultValue = "5")int size){
        return taskService.getAllTasks(page,size);
}
    @GetMapping("/filter")
    public Page<TaskResponseDTO> getByStatus(
            @RequestParam Status status,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {

        return taskService.getByStatus(status, page, size);
    }
}
