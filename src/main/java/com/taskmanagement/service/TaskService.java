package com.taskmanagement.service;

import com.taskmanagement.entity.Task;
import com.taskmanagement.enums.TaskStatus;

import java.util.List;

public interface TaskService {
    List<Task> getAllTasks();
    Task save(Task task);
    Task getTaskById(Long id);
    void deleteTask(Long id);
    List<Task> searchByName(String name);
    List<Task> filterByStatus(TaskStatus status);
    List<Task> filterByHours(Integer min, Integer max);
    List<Task> sortByNameAsc();
}
