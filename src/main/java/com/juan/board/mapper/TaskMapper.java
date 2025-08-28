package com.juan.board.mapper;

import com.juan.board.domain.Task;
import com.juan.board.dto.TaskDTO;

public class TaskMapper {
    public static TaskDTO toDTO(Task t) {
        TaskDTO dto = new TaskDTO();
        dto.id = t.getId();
        dto.title = t.getTitle();
        dto.description = t.getDescription();
        dto.status = t.getStatus();
        dto.priority = t.getPriority();
        dto.dueDate = t.getDueDate();
        dto.createdAt = t.getCreatedAt();
        dto.updatedAt = t.getUpdatedAt();
        return dto;
    }
}
