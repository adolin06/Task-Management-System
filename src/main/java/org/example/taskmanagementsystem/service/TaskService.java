package org.example.taskmanagementsystem.service;

import org.example.taskmanagementsystem.Task;
import org.example.taskmanagementsystem.TaskPriority;
import org.example.taskmanagementsystem.TaskStatus;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class TaskService {

    private final Map<Long, Task> tasks;
    private AtomicLong counterId;

    public TaskService() {
        tasks = new HashMap<>();
        counterId = new AtomicLong(1);
        tasks.put(1L, new Task(
                1L,
                2L,
                3L,
                TaskStatus.CREATED,
                LocalDateTime.now(),
                LocalDate.now().plusDays(2),
                TaskPriority.MEDIUM,
                "Hello World"));
    }

    public Task getTask(long id) {
        if(!tasks.containsKey(id)){
            throw new NoSuchElementException("No task with id " + id);
        }
        return tasks.get(id);
    }

    public List<Task> findAllTasks() {
        return tasks.values().stream().toList();
    }

    public Task createTask(Task taskToCreate) {
        if(taskToCreate.getId() != null){
            throw new NoSuchElementException("Id must be empty!");
        }
        if(taskToCreate.getStatus() != null){
            throw new NoSuchElementException("Status must be empty!");
        }
        if(taskToCreate.getCreationDateTime() != null){
            throw new NoSuchElementException("The creation date is set automatically.");
        }
        if(tasks.containsKey(taskToCreate.getId())){
            throw new NoSuchElementException("Task with id " + taskToCreate.getId() + " already exists");
        }

        var taskId = counterId.incrementAndGet();
        return tasks.put(taskId,new Task(
                taskId,
                taskToCreate.getCreatorId(),
                taskToCreate.getAssignedUserId(),
                TaskStatus.CREATED,
                LocalDateTime.now(),
                taskToCreate.getDeadline(),
                taskToCreate.getPrioprity(),
                taskToCreate.getDescription()));
    }

    public Task updateTask(Long id, Task taskToUpdate) {
        if(!tasks.containsKey(id)){
            throw new NoSuchElementException("No task with id " + id);
        }
        if(taskToUpdate.getStatus() == TaskStatus.DONE){
            throw new NoSuchElementException("Task with id " + id + " is already done!");
        }
        var taskUpdated = new Task(id,
                taskToUpdate.getCreatorId(),
                taskToUpdate.getAssignedUserId(),
                TaskStatus.CREATED,
                LocalDateTime.now(),
                taskToUpdate.getDeadline(),
                taskToUpdate.getPrioprity(),
                taskToUpdate.getDescription()
                );
        tasks.put(id,taskUpdated);
        return taskUpdated;
    }

    public void deleteTask(Long id) {
        if(!tasks.containsKey(id)){
            throw new NoSuchElementException("No task with id " + id);
        }
        tasks.remove(id);
    }
}
