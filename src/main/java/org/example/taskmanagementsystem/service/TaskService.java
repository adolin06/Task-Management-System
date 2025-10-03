package org.example.taskmanagementsystem.service;

import jakarta.persistence.EntityNotFoundException;
import jakarta.persistence.Table;
import org.example.taskmanagementsystem.Task;
import org.example.taskmanagementsystem.TaskStatus;
import org.example.taskmanagementsystem.repository.Entity.TaskEntity;
import org.example.taskmanagementsystem.repository.TaskRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;


@Service
public class TaskService {
    private final TaskRepository taskRepository;
    private Logger log = LoggerFactory.getLogger(TaskService.class);


    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;

    }

    public Task getTask(long id) {
        var taskEntity = taskRepository.findById(id).orElseThrow(
                ()-> new EntityNotFoundException("Task with id:= " + id + "not found"));
        return toDomainTask(taskEntity);
    }

    public List<Task> findAllTasks() {
        List<TaskEntity> tasks = taskRepository.findAll();
        return tasks.stream().map(this::toDomainTask).toList();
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
        var taskToSave = new TaskEntity(
                null,
                taskToCreate.getCreatorId(),
                taskToCreate.getAssignedUserId(),
                TaskStatus.CREATED,
                LocalDateTime.now(),
                taskToCreate.getDeadline(),
                taskToCreate.getPrioprity(),
                taskToCreate.getDescription());

        var savedTask = taskRepository.save(taskToSave);

        return toDomainTask(savedTask);
    }

    public Task updateTask(Long id, Task taskToUpdate) {
        if(taskToUpdate.getStatus() != null){
            throw new NoSuchElementException("Status must be empty!");
        }
        var taskEntity = taskRepository.findById(id).orElseThrow(
                ()-> new EntityNotFoundException("Task with id:= " + id + "not found"));
        if(taskEntity.getStatus() == TaskStatus.DONE){
            throw new NoSuchElementException("Task with id " + id + " is already done!");
        }
        var updatedTask = new TaskEntity(id,
                taskToUpdate.getCreatorId(),
                taskToUpdate.getAssignedUserId(),
                TaskStatus.CREATED,
                LocalDateTime.now(),
                taskToUpdate.getDeadline(),
                taskToUpdate.getPrioprity(),
                taskToUpdate.getDescription()
                );
        taskRepository.save(updatedTask);
        return toDomainTask(updatedTask);
    }

    public void deleteTask(Long id) {
        var taskToDelete = taskRepository.findById(id).orElseThrow(
                ()->new EntityNotFoundException("Task with id:= " + id + "not found"));
        taskRepository.delete(taskToDelete);
    }

    private Task toDomainTask(TaskEntity task){
        return new Task(
                task.getId(),
                task.getCreatorId(),
                task.getAssignedUserId(),
                task.getStatus(),
                task.getCreationDateTime(),
                task.getDeadline(),
                task.getPrioprity(),
                task.getDescription()
        );
    }

    public Task startTask(Long id) {
        var taskEntity = taskRepository.findById(id).orElseThrow(
                ()->new EntityNotFoundException("Task with id:= " + id + " not found"));
        if(taskEntity.getAssignedUserId() == null){
            throw new NullPointerException("Assigned user id is empty!");
        }
        if(checkCountAssignedTask(taskEntity) >= 4){
            throw new NoSuchElementException("The user has more than 4 assigned tasks");
        }
        taskEntity.setStatus(TaskStatus.IN_PROGRESS);
        return toDomainTask(taskRepository.save(taskEntity));
    }

    private int checkCountAssignedTask(TaskEntity taskEntity){
        List<Long> countTask = taskRepository.findCountAssignedTasksByUserId(
                taskEntity.getAssignedUserId(),TaskStatus.IN_PROGRESS);

        return countTask.size();
    }
}
