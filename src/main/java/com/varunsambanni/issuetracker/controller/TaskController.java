package com.varunsambanni.issuetracker.controller;

import com.varunsambanni.issuetracker.dto.CreateTaskRequest;
import com.varunsambanni.issuetracker.dto.TaskResponse;
import com.varunsambanni.issuetracker.dto.UpdateTaskRequest;
import com.varunsambanni.issuetracker.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Page;
import org.springframework.data.web.PageableDefault;

@RestController
@RequestMapping("/api/projects/{projectId}/tasks")
public class TaskController {
    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @GetMapping
    public Page<TaskResponse> getTasksForProject(@PathVariable Long projectId, @PageableDefault (size =10, sort="id") Pageable pageable ) {
        return taskService.getTasksForProject(projectId, pageable);
    }

    @GetMapping("/{taskId}")
    public TaskResponse getTask(
            @PathVariable Long projectId,
            @PathVariable Long taskId
    ) {
        return taskService.getTask(projectId, taskId);
    }

    @PostMapping
    public ResponseEntity<TaskResponse> createTask(
            @PathVariable Long projectId,
            @Valid @RequestBody CreateTaskRequest request
    ) {
        TaskResponse createdTask = taskService.createTask(projectId, request);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdTask);
    }

    @PutMapping("/{taskId}")
    public TaskResponse updateTask(
            @PathVariable Long projectId,
            @PathVariable Long taskId,
            @Valid @RequestBody UpdateTaskRequest request
    ) {
        return taskService.updateTask(projectId, taskId, request);
    }

    @DeleteMapping("/{taskId}")
    public ResponseEntity<Void> deleteTask(
            @PathVariable Long projectId,
            @PathVariable Long taskId
    ) {
        taskService.deleteTask(projectId, taskId);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{taskId}/tags/{tagId}")
    public TaskResponse addTagToTask(
            @PathVariable Long projectId,
            @PathVariable Long taskId,
            @PathVariable Long tagId
    ){
        return taskService.addTagToTask(projectId, taskId, tagId) ;
    }

    @DeleteMapping("/{taskId}/tags/{tagId}")
    public ResponseEntity<Void> removeTagFromTask(
            @PathVariable Long projectId,
            @PathVariable Long taskId,
            @PathVariable Long tagId
    ){
        taskService.removeTagFromTask(
                projectId,
                taskId,
                tagId
        );
        return ResponseEntity.noContent().build();
    }

}
