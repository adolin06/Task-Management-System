package org.example.taskmanagementsystem.service;

import org.example.taskmanagementsystem.Task;
import org.example.taskmanagementsystem.TaskPriority;
import org.example.taskmanagementsystem.TaskStatus;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class TaskService {

    private final Map<Long, Task> tasks;

    public TaskService() {
        tasks = new HashMap<>();
        tasks.put(1L,new Task(1L,1L,2L,TaskStatus.CREATED,LocalDateTime.now(),LocalDateTime.now().plusDays(2),TaskPriority.MEDIUM,"Create commit"));
        tasks.put(2L,new Task(2L,1L,2L,TaskStatus.CREATED,LocalDateTime.now(),LocalDateTime.now().plusDays(1),TaskPriority.HIGH,"Create commit2"));
        tasks.put(3L,new Task(3L,3L,2L,TaskStatus.CREATED,LocalDateTime.now(),LocalDateTime.now().plusDays(3),TaskPriority.LOW,"Create commit3"));
        tasks.put(4L,new Task(4L,2L,2L,TaskStatus.CREATED,LocalDateTime.now(),LocalDateTime.now().plusDays(4),TaskPriority.LOW,"Create commit4"));
    }

    public Task getTask(long id) {
        return tasks.get(id);
    }

    public List<Task> findAllTasks() {
        return tasks.values().stream().toList();
    }
}
