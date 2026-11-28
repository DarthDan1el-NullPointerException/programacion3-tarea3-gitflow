package com.itla.tasks;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

/** UPDATE: PUT /api/tasks/{id} */
@RestController
@RequestMapping("/api/tasks")
public class TaskUpdateController {

    private final TaskRepository repository;

    public TaskUpdateController(TaskRepository repository) {
        this.repository = repository;
    }

    @PutMapping("/{id}")
    public Task update(@PathVariable Long id, @Valid @RequestBody Task data) {
        Task task = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Tarea no encontrada"));
        task.setTitle(data.getTitle());
        task.setDescription(data.getDescription());
        task.setCompleted(data.isCompleted());
        return repository.save(task);
    }
}