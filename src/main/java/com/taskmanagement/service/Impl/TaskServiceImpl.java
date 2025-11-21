package com.taskmanagement.service.Impl;

import com.taskmanagement.entity.Task;
import com.taskmanagement.enums.TaskStatus;
import com.taskmanagement.repository.TaskRepository;
import com.taskmanagement.service.TaskService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class TaskServiceImpl implements TaskService {

    private final TaskRepository taskRepository;

    @Override
    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    @Override
    public Task save(Task task) {
        return taskRepository.save(task);
    }

    @Override
    public Task getTaskById(Long id) {
        return taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy công việc với id = " + id));
    }

    @Override
    public void deleteTask(Long id) {
        if (!taskRepository.existsById(id)) {
            throw new RuntimeException("Không tồn tại Task với id = " + id);
        }
        taskRepository.deleteById(id);
    }

    @Override
    public List<Task> searchByName(String name) {
        return taskRepository.findByNameContainingIgnoreCase(name);
    }

    @Override
    public List<Task> filterByStatus(TaskStatus status) {
        return taskRepository.findByStatus(status);
    }

    @Override
    public List<Task> filterByHours(Integer min, Integer max) {
        return taskRepository.findByHoursBetween(min, max);
    }

    @Override
    public List<Task> sortByNameAsc() {
        return taskRepository.findAllByOrderByNameAsc();
    }
}
