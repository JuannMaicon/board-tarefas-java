package com.juan.board.dto;

import com.juan.board.domain.Priority;
import com.juan.board.domain.Status;
import java.time.LocalDate;
import java.time.OffsetDateTime;

public class TaskDTO {
    public Long id;
    public String title;
    public String description;
    public Status status;
    public Priority priority;
    public LocalDate dueDate;
    public OffsetDateTime createdAt;
    public OffsetDateTime updatedAt;
}
