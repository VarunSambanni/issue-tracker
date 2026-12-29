package com.varunsambanni.issuetracker.dto;

import com.varunsambanni.issuetracker.entity.TaskPriority;
import com.varunsambanni.issuetracker.entity.TaskStatus;


import java.time.Instant;
import java.time.LocalDate;
import java.util.Set;

public record TaskResponse(
        Long id,
        Long projectId,
        String title,
        String description,
        TaskStatus status,
        TaskPriority priority,
        LocalDate dueDate,
        Set<TagResponse> tags,
        Instant createdAt,
        Instant updatedAt
) {
}