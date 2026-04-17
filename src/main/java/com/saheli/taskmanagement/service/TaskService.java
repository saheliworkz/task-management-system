package com.saheli.taskmanagement.service;

import com.saheli.taskmanagement.entity.Task;
import com.saheli.taskmanagement.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

import com.saheli.taskmanagement.exception.BadRequestException;
import com.saheli.taskmanagement.exception.ResourceNotFoundException;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

@Service
public class TaskService {

    @Autowired
    private TaskRepository taskRepository;

    // Save a new task
    public Task saveTask(Task task) {

        if (task.getDueDate() != null &&
                task.getDueDate().isBefore(LocalDate.now())) {

            throw new BadRequestException(
                    "Due date cannot be in the past");
        }

        return taskRepository.save(task);
    }

   
    // Get task by ID
    public Task getTaskById(Long id) {

        return taskRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Task not found with id: " + id));
    }

    // Update task
    public Task updateTask(Long id, Task task) {

        Task existingTask = taskRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Task not found with id: " + id));

        if (task.getDueDate() != null &&
                task.getDueDate().isBefore(LocalDate.now())) {

            throw new BadRequestException(
                    "Due date cannot be in the past");
        }

        if (task.getStatus() != null &&
                !task.getStatus().equalsIgnoreCase("PENDING") &&
                !task.getStatus().equalsIgnoreCase("IN_PROGRESS") &&
                !task.getStatus().equalsIgnoreCase("COMPLETED")) {

            throw new BadRequestException(
                    "Invalid status value");
        }

        existingTask.setTitle(task.getTitle());
        existingTask.setDescription(task.getDescription());
        existingTask.setStatus(task.getStatus());
        existingTask.setDueDate(task.getDueDate());

        return taskRepository.save(existingTask);
    }

    // Delete task
    public void deleteTask(Long id) {

        Task task = taskRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Task not found with id: " + id));

        taskRepository.delete(task);
    }
    // Get all tasks
    public Page<Task> getAllTasks(int page, int size) {

    Pageable pageable =
            PageRequest.of(page, size);

    return taskRepository.findAll(pageable);
}
}