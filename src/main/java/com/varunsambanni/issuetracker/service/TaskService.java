package com.varunsambanni.issuetracker.service;

import com.varunsambanni.issuetracker.dto.CreateTaskRequest;
import com.varunsambanni.issuetracker.dto.TaskResponse;
import com.varunsambanni.issuetracker.dto.UpdateTaskRequest;
import com.varunsambanni.issuetracker.entity.*;
import com.varunsambanni.issuetracker.exception.ProjectNotFoundException;
import com.varunsambanni.issuetracker.exception.TaskNotFoundException;
import com.varunsambanni.issuetracker.repository.ProjectRepository;
import com.varunsambanni.issuetracker.repository.TaskRepository;
import com.varunsambanni.issuetracker.repository.specification.TaskSpecifications;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.varunsambanni.issuetracker.dto.TagResponse;
import com.varunsambanni.issuetracker.exception.TagNotFoundException;
import com.varunsambanni.issuetracker.repository.TagRepository;

import java.util.List;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Page;
import java.util.stream.Collectors;
import java.util.Set;

@Service
@Transactional(readOnly = true)
public class TaskService {

    private final TaskRepository taskRepository;
    private final ProjectRepository projectRepository;
    private final TagRepository tagRepository;

    public TaskService(TaskRepository taskRepository,
                       ProjectRepository projectRepository, TagRepository tagRepository){
        this.taskRepository = taskRepository;
        this.projectRepository = projectRepository;
        this.tagRepository = tagRepository;
    }

    public Page<TaskResponse> getTasksForProject(Long projectId, TaskStatus status, TaskPriority priority, String title, Long tagId, Pageable pageable){
        findProject(projectId);
        Specification<Task> specification = TaskSpecifications.belongsToProject(projectId);

        if (status != null){
            specification = specification.and(TaskSpecifications.hasStatus(status)) ;
        }

        if (priority != null){
            specification = specification.and(TaskSpecifications.hasPriority(priority)) ;
        }

        if (title != null && !title.isBlank()){
            specification = specification.and(TaskSpecifications.titleContains(title.trim())) ;
        }

        if (tagId != null){
            specification = specification.and(TaskSpecifications.hasTag(tagId));
        }

        return taskRepository.findAll(specification, pageable).map(this::toResponse) ;

    }

    public TaskResponse getTask(Long projectId, Long taskId){
        return toResponse(findTask(projectId, taskId)) ;
    }

    @Transactional
    public TaskResponse createTask(Long projectId, CreateTaskRequest request){
        Project project = findProject(projectId) ;

        Task task = new Task(
                request.title(),
                request.description(),
                request.status(),
                request.priority(),
                request.dueDate(),
                project
        );

        Task savedTask = taskRepository.save(task);

        return toResponse(savedTask);
    }

    @Transactional
    public TaskResponse updateTask(Long projectId,
                                   Long taskId,
                                   UpdateTaskRequest request ){
        Task task = findTask(projectId, taskId);
        task.update(
                request.title(),
                request.description(),
                request.status(),
                request.priority(),
                request.dueDate()
        );

        return toResponse(task);
    }

    @Transactional
    public void deleteTask(
            Long projectId,
            Long taskId
    ) {
        Task task = findTask(projectId, taskId);
        taskRepository.delete(task);
    }

    private Project findProject(Long projectId) {
        return projectRepository.findById(projectId)
                .orElseThrow(
                        () -> new ProjectNotFoundException(projectId)
                );
    }

    private Task findTask(
            Long projectId,
            Long taskId
    ) {
        return taskRepository
                .findByIdAndProject_Id(taskId, projectId)
                .orElseThrow(
                        () -> new TaskNotFoundException(
                                taskId,
                                projectId
                        )
                );
    }

    private TaskResponse toResponse(Task task) {
        Set<TagResponse> tags = task.getTags().stream().map(tag -> new TagResponse(tag.getId(), tag.getName())).collect(Collectors.toSet()) ;

        return new TaskResponse(
                task.getId(),
                task.getProject().getId(),
                task.getTitle(),
                task.getDescription(),
                task.getStatus(),
                task.getPriority(),
                task.getDueDate(),
                tags,
                task.getCreatedAt(),
                task.getUpdatedAt()
        );
    }

    @Transactional
    public TaskResponse addTagToTask(Long projectId, Long taskId, Long tagId){
        Task task = findTask(projectId, taskId);
        Tag tag = findTag(tagId);
        task.addTag(tag) ;
        return toResponse(task);
    }

    @Transactional
    public void removeTagFromTask(Long projectId, Long taskId, Long tagId) {
        Task task = findTask(projectId, taskId);
        Tag tag = findTag(tagId);
        task.removeTag(tag);
    }

    private Tag findTag(Long tagId) {
        return tagRepository.findById(tagId).orElseThrow(() -> new TagNotFoundException(tagId)) ;
    }
}
