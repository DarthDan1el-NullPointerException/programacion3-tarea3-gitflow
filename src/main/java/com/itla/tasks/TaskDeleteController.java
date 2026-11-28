package com.itla.tasks;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

/** DELETE: DELETE /api/tasks/{id} */
@RestController
@RequestMapping("/api/tasks")
public class TaskDeleteController {

    private final TaskRepository repository;

    public TaskDeleteController(TaskRepository repository) {
        this.repository = repository;
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        if (!repository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Tarea no encontrada");
        }
        repository.deleteById(id);
    }
}