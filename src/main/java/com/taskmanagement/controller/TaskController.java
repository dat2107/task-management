package com.taskmanagement.controller;

import com.taskmanagement.entity.Task;
import com.taskmanagement.enums.TaskStatus;
import com.taskmanagement.service.TaskService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import jakarta.validation.Valid;
import java.io.IOException;
import java.nio.file.*;

@Controller
@RequiredArgsConstructor
@RequestMapping("/tasks")
@SessionAttributes("task")
public class TaskController {

    private final TaskService taskService;

    @ModelAttribute("task")
    public Task getTask() {
        return new Task();
    }

    @GetMapping
    public String listTasks(Model model) {
        model.addAttribute("tasks", taskService.getAllTasks());
        model.addAttribute("statuses", TaskStatus.values());
        return "list";
    }

    @GetMapping("/create")
    public String createForm(Model model) {
        model.addAttribute("task", new Task());
        model.addAttribute("statuses", TaskStatus.values());
        return "form";
    }

    @PostMapping("/save")
    public String saveTask(
            @Valid @ModelAttribute("task") Task task,
            BindingResult result,
            @RequestParam(value = "file", required = false) MultipartFile file,
            Model model) throws IOException {

        if (result.hasErrors()) {
            model.addAttribute("statuses", TaskStatus.values());
            return "form";   // giữ nguyên form, không redirect
        }

        if (file != null && !file.isEmpty()) {
            String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();
            Path uploadPath = Paths.get("uploads");
            if (!Files.exists(uploadPath)) {
                Files.createDirectories(uploadPath);
            }
            file.transferTo(uploadPath.resolve(fileName));
            task.setImage(fileName);
        }

        taskService.save(task);
        return "redirect:/tasks";
    }


    @GetMapping("/edit/{id}")
    public String editTask(@PathVariable Long id, Model model) {
        model.addAttribute("task", taskService.getTaskById(id));
        model.addAttribute("statuses", TaskStatus.values());
        return "form";
    }

    @GetMapping("/delete/{id}")
    public String deleteTask(@PathVariable Long id) {
        taskService.deleteTask(id);
        return "redirect:/tasks";
    }

    @GetMapping("/search")
    public String searchByName(@RequestParam String name, Model model) {
        model.addAttribute("tasks", taskService.searchByName(name));
        model.addAttribute("statuses", TaskStatus.values());
        return "list";
    }

    @GetMapping("/filter/status")
    public String filterByStatus(@RequestParam TaskStatus status, Model model) {
        model.addAttribute("tasks", taskService.filterByStatus(status));
        model.addAttribute("statuses", TaskStatus.values());
        return "list";
    }

    @GetMapping("/filter/hours")
    public String filterByHours(@RequestParam Integer min,
                                @RequestParam Integer max,
                                Model model) {
        model.addAttribute("tasks", taskService.filterByHours(min, max));
        model.addAttribute("statuses", TaskStatus.values());
        return "list";
    }

    @GetMapping("/sort")
    public String sortByName(Model model) {
        model.addAttribute("tasks", taskService.sortByNameAsc());
        model.addAttribute("statuses", TaskStatus.values());
        return "list";
    }
}
