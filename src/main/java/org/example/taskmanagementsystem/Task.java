package org.example.taskmanagementsystem;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Task {

    private Long id;
    private Long creatorId;
    private Long assignedUserId;
    private TaskStatus status;
    private LocalDateTime creationDateTime;
    private LocalDate deadline;
    private TaskPriority prioprity;
    private String description;

}
