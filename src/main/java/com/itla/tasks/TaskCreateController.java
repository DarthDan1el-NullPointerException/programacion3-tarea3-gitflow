package com.itla.tasks;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/tasks")
public class TaskCreateController {

    private final TaskRepository repository;

    public TaskCreateController(TaskRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Task create(@Valid @RequestBody Task task) {
        task.setId(null); // fuerza a que se cree un registro nuevo
        return repository.save(task);
    }
}