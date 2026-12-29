package com.varunsambanni.issuetracker.repository.specification;

import com.varunsambanni.issuetracker.entity.Task;
import com.varunsambanni.issuetracker.entity.TaskPriority;
import com.varunsambanni.issuetracker.entity.TaskStatus;
import org.springframework.data.jpa.domain.Specification;

import java.util.Locale;

public class TaskSpecifications {
    private TaskSpecifications(){

    }

    public static Specification<Task> belongsToProject(Long projectId){
        return (root, query, criteriaBuilder) -> criteriaBuilder.equal(root.get("project").get("id"), projectId);
    }

    public static Specification<Task> hasStatus(TaskStatus status){
        return (root, query, criteriaBuilder) -> criteriaBuilder.equal(root.get("status"), status);
    }

    public static Specification<Task> hasPriority(TaskPriority priority){
        return (root, query, criteriaBuilder) -> criteriaBuilder.equal(root.get("priority"), priority) ;
    }

    public static Specification<Task> titleContains(String title){
        String pattern =  "%" + title.toLowerCase(Locale.ROOT) + "%";
        return (root, query, criteriaBuilder) -> criteriaBuilder.like(criteriaBuilder.lower(root.get("title")), pattern) ;
    }

    public static Specification<Task> hasTag(Long tagId){
        return (root, query, criteriaBuilder) -> {
            query.distinct(true) ;
            return criteriaBuilder.equal(root.join("tags").get("id"), tagId);
        };
    }


}
