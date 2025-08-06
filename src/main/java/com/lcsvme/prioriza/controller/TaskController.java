package com.lcsvme.prioriza.controller;

import com.lcsvme.prioriza.model.Task;
import com.lcsvme.prioriza.model.User;
import com.lcsvme.prioriza.repository.TaskRepository;
import com.lcsvme.prioriza.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/tasks")
public class TaskController {
    @Autowired private TaskRepository taskRepo;
    @Autowired private UserRepository userRepo;

    @GetMapping
    public List<Task> getTasks(Authentication auth) {
        User user = userRepo.findByUsername(auth.getName()).orElseThrow();
        return taskRepo.findByUser(user);
    }

    @PostMapping
    public Task createTask(@RequestBody Task task, Authentication auth) {
        User user = userRepo.findByUsername(auth.getName()).orElseThrow();
        task.setUser(user);
        return taskRepo.save(task);
    }

    @PutMapping("/{id}")
    public Task updateTask(@PathVariable Long id, @RequestBody Task update, Authentication auth) {
        Task task = taskRepo.findById(id).orElseThrow();
        task.setTitle(update.getTitle());
        task.setDescription(update.getDescription());
        task.setCompleted(update.isCompleted());
        return taskRepo.save(task);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteTask(@PathVariable Long id) {
        taskRepo.deleteById(id);
        return ResponseEntity.ok().build();
    }
}
