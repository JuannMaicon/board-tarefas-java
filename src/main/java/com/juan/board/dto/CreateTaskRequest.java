package com.juan.board.dto;

import com.juan.board.domain.Priority;
import com.juan.board.domain.Status;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;

public class CreateTaskRequest {
    @NotBlank
    @Size(max = 140)
    public String title;
    @Size(max = 2000)
    public String description;
    public Status status = Status.TODO;
    public Priority priority = Priority.MEDIUM;
    public LocalDate dueDate;
}
