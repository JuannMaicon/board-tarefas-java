package com.juan.board.service;

import com.juan.board.domain.Priority;
import com.juan.board.domain.Status;
import com.juan.board.domain.Task;
import com.juan.board.dto.CreateTaskRequest;
import com.juan.board.dto.UpdateTaskRequest;
import com.juan.board.exception.NotFoundException;
import com.juan.board.repository.TaskRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;

@Service
public class TaskService {

    private final TaskRepository repo;

    public TaskService(TaskRepository repo) {
        this.repo = repo;
    }

    public Page<Task> list(String q, Status status, LocalDate dueFrom, LocalDate dueTo, int page, int size) {
        Pageable pageable = PageRequest.of(page, Math.min(Math.max(size, 1), 100));
        return repo.search(q == null || q.isBlank() ? null : q, status, dueFrom, dueTo, pageable);
    }

    public Task get(Long id) {
        return repo.findById(id).orElseThrow(() -> new NotFoundException("Tarefa " + id + " não encontrada"));
    }

    @Transactional
    public Task create(CreateTaskRequest r) {
        Task t = new Task();
        t.setTitle(r.title);
        t.setDescription(r.description);
        t.setStatus(r.status == null ? Status.TODO : r.status);
        t.setPriority(r.priority == null ? Priority.MEDIUM : r.priority);
        t.setDueDate(r.dueDate);
        return repo.save(t);
    }

    @Transactional
    public Task update(Long id, UpdateTaskRequest r) {
        Task t = get(id);
        if (r.title != null) t.setTitle(r.title);
        if (r.description != null) t.setDescription(r.description);
        if (r.status != null) t.setStatus(r.status);
        if (r.priority != null) t.setPriority(r.priority);
        if (r.dueDate != null) t.setDueDate(r.dueDate);
        return repo.save(t);
    }

    @Transactional
    public Task move(Long id, Status to) {
        Task t = get(id);
        t.setStatus(to);
        return repo.save(t);
    }

    @Transactional
    public void delete(Long id) {
        if (!repo.existsById(id)) throw new NotFoundException("Tarefa " + id + " não encontrada");
        repo.deleteById(id);
    }
}
