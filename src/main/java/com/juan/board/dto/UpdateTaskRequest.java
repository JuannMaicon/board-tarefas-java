package com.juan.board.dto;

import com.juan.board.domain.Priority;
import com.juan.board.domain.Status;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;

public class UpdateTaskRequest {
    @Size(max = 140)
    public String title;
    @Size(max = 2000)
    public String description;
    public Status status;
    public Priority priority;
    public LocalDate dueDate;
}
