package com.varunsambanni.issuetracker.controller;

import com.varunsambanni.issuetracker.dto.CreateTagRequest;
import com.varunsambanni.issuetracker.dto.TagResponse;
import com.varunsambanni.issuetracker.service.TagService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/tags")
public class TagController {
    private final TagService tagService;

    public TagController(TagService tagService){
        this.tagService = tagService;
    }

    @GetMapping
    public List<TagResponse> getAllTags(){
        return tagService.getAllTags();
    }

    @PostMapping
    public ResponseEntity<TagResponse> createTag(
            @Valid @RequestBody CreateTagRequest request
    ){
        TagResponse createdTag = tagService.createTag(request) ;
        return ResponseEntity.status(HttpStatus.CREATED).body(createdTag) ;
    }

    @DeleteMapping("/{tagId}")
    public ResponseEntity<Void> deleteTag(
            @PathVariable Long tagId
    ){
        tagService.deleteTag(tagId);
        return ResponseEntity.noContent().build();
    }
}
