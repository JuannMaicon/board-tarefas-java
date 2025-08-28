package com.juan.board.controller;

import com.juan.board.domain.Status;
import com.juan.board.domain.Task;
import com.juan.board.dto.CreateTaskRequest;
import com.juan.board.dto.TaskDTO;
import com.juan.board.dto.UpdateTaskRequest;
import com.juan.board.mapper.TaskMapper;
import com.juan.board.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private final TaskService service;

    public TaskController(TaskService service) {
        this.service = service;
    }

    @GetMapping
    public Page<TaskDTO> list(@RequestParam(required = false) String q,
                              @RequestParam(required = false) Status status,
                              @RequestParam(required = false) LocalDate dueFrom,
                              @RequestParam(required = false) LocalDate dueTo,
                              @RequestParam(defaultValue = "0") int page,
                              @RequestParam(defaultValue = "20") int size) {
        return service.list(q, status, dueFrom, dueTo, page, size).map(TaskMapper::toDTO);
    }

    @GetMapping("/{id}")
    public TaskDTO get(@PathVariable Long id) {
        return TaskMapper.toDTO(service.get(id));
    }

    @PostMapping
    public TaskDTO create(@Valid @RequestBody CreateTaskRequest r) {
        return TaskMapper.toDTO(service.create(r));
    }

    @PutMapping("/{id}")
    public TaskDTO update(@PathVariable Long id, @Valid @RequestBody UpdateTaskRequest r) {
        return TaskMapper.toDTO(service.update(id, r));
    }

    @PatchMapping("/{id}/move")
    public TaskDTO move(@PathVariable Long id, @RequestParam Status to) {
        return TaskMapper.toDTO(service.move(id, to));
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
