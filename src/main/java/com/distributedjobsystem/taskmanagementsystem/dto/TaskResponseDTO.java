package com.distributedjobsystem.taskmanagementsystem.dto;

import ch.qos.logback.core.status.Status;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TaskResponseDTO{

    private Long id;
    private String title;
    private String description;
    private Status status;
}
