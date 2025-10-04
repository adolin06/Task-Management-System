package org.example.taskmanagementsystem;


import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Null;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Task {
    @Null
    private Long id;
    @NotNull
    private Long creatorId;

    private Long assignedUserId;
    @Null
    private TaskStatus status;
    @Null
    private LocalDateTime creationDateTime;
    @Future
    @NotNull
    private LocalDate deadline;
    @NotNull
    private TaskPriority prioprity;
    private String description;
    @Null
    private LocalDateTime doneDateTime;

}
