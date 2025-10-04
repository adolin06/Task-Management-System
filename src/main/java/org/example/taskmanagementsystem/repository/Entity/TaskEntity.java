package org.example.taskmanagementsystem.repository.Entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.taskmanagementsystem.TaskPriority;
import org.example.taskmanagementsystem.TaskStatus;


import java.time.LocalDate;
import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
@Table(name = "tasks")
public class TaskEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @Column(name = "creator_id")
    private Long creatorId;
    @Column(name = "assigned_user_id")
    private Long assignedUserId;
    @Column(name = "status")
    @Enumerated(EnumType.STRING)
    private TaskStatus status;
    @Column(name = "creation_date")
    private LocalDateTime creationDateTime;
    @Column(name = "deadline")
    private LocalDate deadline;
    @Column
    @Enumerated(EnumType.STRING)
    private TaskPriority prioprity;
    @Column(name = "description")
    private String description;
    @Column(name = "done_date_time")
    private LocalDateTime doneDateTime;
}
