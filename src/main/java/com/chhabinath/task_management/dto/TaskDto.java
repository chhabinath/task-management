package com.chhabinath.task_management.dto;

import java.time.LocalDate;
import lombok.Data;

@Data
public class TaskDto {
    private String title;
    private String description;
    private LocalDate deadline;
    private String priority;
    private String status;
}
